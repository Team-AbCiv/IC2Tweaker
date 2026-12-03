# IC2 Additions Support

All classes are available under the `mods.ic2additions` package.

## Alloy Melter

```zenscript
import mods.ic2additions.AlloyMelter;

// 2 inputs
AlloyMelter.addRecipe(<ic2:ingot:5>, <ore:ingotIron>, <ore:dustCoal> * 4);

// 3 inputs
AlloyMelter.addRecipe(<ic2:crafting:3>, <ic2:plate:iron>, <ic2:plate:bronze>, <ic2:plate:tin>);

// Remove by output
AlloyMelter.removeRecipe(<ic2:ingot:5>);
```

## Advanced Assembler

```zenscript
import mods.ic2additions.AdvancedAssembler;

// Items only
AdvancedAssembler.addRecipe([<minecraft:diamond>], 10000, <ore:ingotIron>, <ore:ingotGold>);

// With fluids
AdvancedAssembler.addRecipe([<minecraft:emerald>], 20000, [<liquid:water> * 1000], <minecraft:coal>);

// Remove by any output
AdvancedAssembler.removeRecipe(<minecraft:diamond>);
```

## Breeder Reactor

```zenscript
import mods.ic2additions.BreederReactor;

BreederReactor.addRecipe(<ic2:nuclear:uranium_238>, <ic2:nuclear:small_uranium_235>, 50000, 200);
BreederReactor.removeRecipe(<ic2:nuclear:uranium_238>);
```

## Advanced Centrifuge

```zenscript
import mods.ic2additions.AdvancedCentrifuge;

AdvancedCentrifuge.addRecipe([<ic2:dust:iron>, <ic2:dust:tin>], <ore:crushedIron>, 100);
AdvancedCentrifuge.removeRecipe(<ic2:dust:iron>);
```

## Chemistry Station

```zenscript
import mods.ic2additions.ChemistryStation;

// Item + fluid → item
ChemistryStation.addRecipe(
    [<minecraft:diamond>],
    [] as crafttweaker.liquid.ILiquidStack[],
    5000,
    [<minecraft:coal>],
    [<liquid:water> * 1000]
);

// Pure fluid recipe
ChemistryStation.addRecipe(
    [] as crafttweaker.item.IItemStack[],
    [<liquid:ic2distilled_water> * 500],
    2000,
    [] as crafttweaker.item.IIngredient[],
    [<liquid:ic2steam> * 1000]
);

ChemistryStation.removeRecipe(<minecraft:diamond>);
```

## Electrolyzer

```zenscript
import mods.ic2additions.Electrolyzer;

Electrolyzer.addRecipe(<liquid:water> * 1000, <liquid:hydrogen> * 500, <liquid:oxygen> * 500);
Electrolyzer.removeRecipe(<liquid:hydrogen>);
```

## Plasma Forge

```zenscript
import mods.ic2additions.PlasmaForge;

PlasmaForge.addRecipe(<minecraft:nether_star>, 200, 100, <ore:ingotIron> * 4, <ore:ingotGold> * 2);
PlasmaForge.addRecipe(<minecraft:dragon_egg>, 500, 200, <liquid:lava> * 1000, <minecraft:obsidian> * 4);
PlasmaForge.removeRecipe(<minecraft:nether_star>);
```

## Molecular Assembler

```zenscript
import mods.ic2additions.MolecularAssembler;

MolecularAssembler.addRecipe(<minecraft:diamond_block>, <minecraft:diamond> * 9, 10000);
MolecularAssembler.removeRecipe(<minecraft:diamond_block>);
```

## Neutron Irradiator

```zenscript
import mods.ic2additions.NeutronIrradiator;

NeutronIrradiator.addRecipe(<ic2:nuclear:plutonium>, <ic2:nuclear:uranium_238>, 100000, 400, 10, 5);
NeutronIrradiator.addChance(<ic2:nuclear:small_plutonium>, 50, <ic2:nuclear:uranium>, 80000, 300, 8, 3);
NeutronIrradiator.removeRecipe(<ic2:nuclear:plutonium>);
```

## Plasma Heater

```zenscript
import mods.ic2additions.PlasmaHeater;

PlasmaHeater.addRecipe(<liquid:ic2hot_coolant> * 1000, 5000, <liquid:ic2coolant> * 1000);
PlasmaHeater.removeRecipe(<liquid:ic2hot_coolant>);
```

## Leaching Vat

```zenscript
import mods.ic2additions.LeachingVat;

LeachingVat.addRecipe(<ic2:dust:iron>, <ore:crushedIron>, <liquid:ic2sulfuric_acid> * 500);
LeachingVat.removeRecipe(<ic2:dust:iron>);
```

## Notes

- All `removeRecipe` methods remove **all** recipes that produce the given output.
- Ore Dictionary (`<ore:...>`) is supported for item inputs.
- Fluid amounts are in mB (1000 = 1 bucket).
- EU / time / heat values depend on the machine — experiment to find good numbers.
