package org.firsttry.firsttry;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.ArrayList;
import java.util.List;

public class SkillsData {

    public static SubData[] SkillsList = {
            new SubData(new ItemStack(Items.DIAMOND_PICKAXE), "Шахтерство"),
            new SubData(new ItemStack(Items.DIAMOND_AXE), "Лесорубство"),
            new SubData(new ItemStack(Items.DIAMOND_SHOVEL), "Копание"),
            new SubData(new ItemStack(Items.DIAMOND_HOE), "Фермерство"),
    };

    public static class SubData {

        private ItemStack Icon;
        private String Name;
        private int Lvl = 1;
        private int Exp = 0;
        private int ReqExp = 10;
        private float Speed = 2;

        private static float MultiplierMining = 1f;
        private static float MultiplierReqExp = 3f;

        public SubData(ItemStack icon, String name) {
            Icon = icon;
            Name = name;
        }

        public void IncreaseExp() {
            Exp += 1;
            if (Exp >= ReqExp) {
                Lvl += 1;
                Exp = 0;
                ReqExp *= MultiplierReqExp;
                Speed += MultiplierMining;
            }
        }

        public ItemStack GetIcon() { return Icon; }
        public String GetName() { return Name; }
        public int GetLvl() { return Lvl; }
        public int GetExp() { return Exp; }
        public int GetReqExp() { return ReqExp; }
        public float GetSpeed() { return Speed; }
    }
}
