package com.judiraal.arcticnights.util;

import com.judiraal.arcticnights.test.FixtureSupport;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodInsnNode;

import java.io.IOException;

/** Mob-cap accounting may read an available chunk, but must not request one from the level. */
public final class SpawnChunkLoadingContractFixture {
    private SpawnChunkLoadingContractFixture() {
    }

    public static void run() {
        checkTerrainReads(ArcticSpawner.class);
        checkTerrainReads(LoadedHeightmapLookup.class);
    }

    private static void checkTerrainReads(Class<?> type) {
        ClassNode node = new ClassNode();
        try (var input = type.getResourceAsStream(type.getSimpleName() + ".class")) {
            FixtureSupport.check(input != null, "missing class " + type.getName());
            new ClassReader(input).accept(node, ClassReader.SKIP_DEBUG | ClassReader.SKIP_FRAMES);
        } catch (IOException e) {
            throw new IllegalStateException("Unable to inspect " + type.getName(), e);
        }

        // javac can emit ServerLevel as the owner even when Level declares the method.
        for (var method : node.methods) {
            for (var instruction : method.instructions) {
                if (!(instruction instanceof MethodInsnNode call)) continue;
                if (!call.name.equals("getBlockState") && !call.name.equals("getChunk")) continue;
                switch (call.owner) {
                    case "net/minecraft/server/level/ServerLevel",
                         "net/minecraft/world/level/Level",
                         "net/minecraft/world/level/LevelReader" ->
                            throw new AssertionError(type.getSimpleName() + "." + method.name
                                    + " may load terrain through " + call.owner + "." + call.name);
                }
            }
        }
    }
}
