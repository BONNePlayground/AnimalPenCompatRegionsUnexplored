//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.compat.regionsunexplored.mixin;


import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.util.function.IntFunction;
import java.util.function.Supplier;
import java.util.stream.Stream;

import lv.id.bonne.animalpen.compat.regionsunexplored.registry.APCRUBlockRegistry;
import lv.id.bonne.animalpen.registries.AnimalPenTileEntityRegistry;


@Mixin(AnimalPenTileEntityRegistry.class)
public class BlockEntityRegistryMixin
{
    @Redirect(method = "lambda$static$1",
        at = @At(value = "INVOKE",
            target = "Ljava/util/stream/Stream;toArray(Ljava/util/function/IntFunction;)[Ljava/lang/Object;"))
    private static Object[] redirectStream(Stream<?> instance, IntFunction<Object[]> intFunction)
    {
        return Stream.concat(instance,
            APCRUBlockRegistry.ANIMAL_PENS.values().stream().map(Supplier::get)).
            toArray(intFunction);
    }
}
