package mars.mips.instructions.customlangs;

import mars.mips.hardware.*;
import mars.*;
import mars.util.*;
import mars.mips.instructions.*;
import java.util.Random;

public class JujutsuKaisen extends CustomAssembly {

    private final Random random = new Random();

    @Override
    public String getName() {
        return "Jujutsu Kaisen Assembly";
    }

    @Override
    public String getDescription() {
        return "Custom assembly language for cursed energy, combat, and cursed techniques.";
    }

    @Override
    protected void populate() {

        // 1. Cursed Energy
        instructionList.add(
            new BasicInstruction("ce $t1,100",
                "Cursed Energy: Increase a register by an immediate value",
                BasicInstructionFormat.I_FORMAT,
                "001000 fffff 00000 ssssssssssssssss",
                new SimulationCode() {
                    public void simulate(ProgramStatement statement)
                        throws ProcessingException {

                        int[] operands = statement.getOperands();

                        int energy = RegisterFile.getValue(operands[0]);
                        int amount = operands[1] << 16 >> 16;

                        RegisterFile.updateRegister(
                            operands[0], energy + amount);
                    }
                }));

        // 2. Cleave - Sukuna
        instructionList.add(
            new BasicInstruction("cleave $t1,25",
                "Cleave: Reduce the health of a target",
                BasicInstructionFormat.I_FORMAT,
                "001001 fffff 00000 ssssssssssssssss",
                new SimulationCode() {
                    public void simulate(ProgramStatement statement)
                        throws ProcessingException {

                        int[] operands = statement.getOperands();

                        int health = RegisterFile.getValue(operands[0]);
                        int damage = Math.max(0, operands[1] << 16 >> 16);

                        RegisterFile.updateRegister(
                            operands[0], Math.max(0, health - damage));
                    }
                }));

        // 3. Black Flash - Yuji
        instructionList.add(
            new BasicInstruction("blackflash $t1",
                "Black Flash: Multiply attack power by 2.5",
                BasicInstructionFormat.R_FORMAT,
                "000000 fffff 00000 00000 00000 010011",
                new SimulationCode() {
                    public void simulate(ProgramStatement statement)
                        throws ProcessingException {

                        int[] operands = statement.getOperands();

                        int power = RegisterFile.getValue(operands[0]);
                        int result = (int) (power * 2.5);

                        RegisterFile.updateRegister(operands[0], result);
                    }
                }));

        // 4. Chant
        instructionList.add(
            new BasicInstruction("chant label",
                "Chant: Display a message stored in memory",
                BasicInstructionFormat.I_BRANCH_FORMAT,
                "110000 00000 00000 ffffffffffffffff",
                new SimulationCode() {
                    public void simulate(ProgramStatement statement)
                        throws ProcessingException {

                        String label = statement.getOriginalTokenList()
                            .get(1).getValue();

                        int byteAddress = Globals.program
                            .getLocalSymbolTable()
                            .getAddressLocalOrGlobal(label);

                        try {
                            char ch = (char) Globals.memory.getByte(byteAddress);

                            while (ch != 0) {
                                SystemIO.printString(Character.toString(ch));
                                byteAddress++;
                                ch = (char) Globals.memory.getByte(byteAddress);
                            }

                        } catch (AddressErrorException e) {
                            throw new ProcessingException(statement, e);
                        }
                    }
                }));

        // 5. Reverse Cursed Technique
        instructionList.add(
            new BasicInstruction("rct $t1,20",
                "Reverse Cursed Technique: Restore health up to 100",
                BasicInstructionFormat.I_FORMAT,
                "001010 fffff 00000 ssssssssssssssss",
                new SimulationCode() {
                    public void simulate(ProgramStatement statement)
                        throws ProcessingException {

                        int[] operands = statement.getOperands();

                        int health = RegisterFile.getValue(operands[0]);
                        int healing = Math.max(0, operands[1] << 16 >> 16);

                        RegisterFile.updateRegister(
                            operands[0], Math.min(100, health + healing));
                    }
                }));

        // 6. Infinity - Gojo
        instructionList.add(
            new BasicInstruction("infinity $t1,label",
                "Infinity: Branch if cursed energy is at least 30",
                BasicInstructionFormat.I_BRANCH_FORMAT,
                "000100 fffff 00000 ssssssssssssssss",
                new SimulationCode() {
                    public void simulate(ProgramStatement statement)
                        throws ProcessingException {

                        int[] operands = statement.getOperands();

                        int energy = RegisterFile.getValue(operands[0]);

                        if (energy >= 30) {
                            Globals.instructionSet.processBranch(operands[1]);
                        }
                    }
                }));

        // 7. Hollow Purple - Gojo
        instructionList.add(
            new BasicInstruction("purple $t1,$t2",
                "Hollow Purple: Combine two technique power values",
                BasicInstructionFormat.R_FORMAT,
                "000000 fffff sssss 00000 00000 100000",
                new SimulationCode() {
                    public void simulate(ProgramStatement statement)
                        throws ProcessingException {

                        int[] operands = statement.getOperands();

                        int blue = RegisterFile.getValue(operands[0]);
                        int red = RegisterFile.getValue(operands[1]);

                        RegisterFile.updateRegister(
                            operands[0], blue + red);
                    }
                }));

        // 8. Domain Expansion
        instructionList.add(
            new BasicInstruction("domain $t1,$t2",
                "Domain Expansion: Consume 50 energy to deal 75 damage",
                BasicInstructionFormat.R_FORMAT,
                "000000 fffff sssss 00000 00000 100001",
                new SimulationCode() {
                    public void simulate(ProgramStatement statement)
                        throws ProcessingException {

                        int[] operands = statement.getOperands();

                        int energy = RegisterFile.getValue(operands[0]);
                        int health = RegisterFile.getValue(operands[1]);

                        if (energy >= 50) {

                            RegisterFile.updateRegister(
                                operands[0], energy - 50);

                            RegisterFile.updateRegister(
                                operands[1], Math.max(0, health - 75));

                            SystemIO.printString(
                                "Domain Expansion activated!\n");

                        } else {

                            SystemIO.printString(
                                "Insufficient cursed energy!\n");
                        }
                    }
                }));

        // 9. Binding Vow
        instructionList.add(
            new BasicInstruction("bindingvow $t1,$t2",
                "Binding Vow: Sacrifice 20 HP to gain 50 energy",
                BasicInstructionFormat.R_FORMAT,
                "000000 fffff sssss 00000 00000 100010",
                new SimulationCode() {
                    public void simulate(ProgramStatement statement)
                        throws ProcessingException {

                        int[] operands = statement.getOperands();

                        int health = RegisterFile.getValue(operands[0]);
                        int energy = RegisterFile.getValue(operands[1]);

                        if (health > 20) {

                            RegisterFile.updateRegister(
                                operands[0], health - 20);

                            RegisterFile.updateRegister(
                                operands[1], energy + 50);

                            SystemIO.printString(
                                "Binding Vow successful!\n");

                        } else {

                            SystemIO.printString(
                                "Insufficient health for Binding Vow!\n");
                        }
                    }
                }));

        // 10. Divergent Fist - Yuji
        instructionList.add(
            new BasicInstruction("divergent $t1,$t2",
                "Divergent Fist: Perform two consecutive hits",
                BasicInstructionFormat.R_FORMAT,
                "000000 fffff sssss 00000 00000 100011",
                new SimulationCode() {
                    public void simulate(ProgramStatement statement)
                        throws ProcessingException {

                        int[] operands = statement.getOperands();

                        int power = Math.max(0,
                            RegisterFile.getValue(operands[0]));

                        int health = RegisterFile.getValue(operands[1]);

                        int firstHit = power;
                        int secondHit = power / 2;

                        int result = Math.max(0,
                            health - firstHit - secondHit);

                        RegisterFile.updateRegister(operands[1], result);

                        SystemIO.printString(
                            "Divergent Fist!\n");

                        SystemIO.printString(
                            "First hit: " + firstHit + " damage\n");

                        SystemIO.printString(
                            "Second hit: " + secondHit + " damage\n");
                    }
                }));

        // 11. Randomized Impact - Yuji
        instructionList.add(
            new BasicInstruction("impact $t1,$t2",
                "Impact: 25 percent chance of landing Black Flash",
                BasicInstructionFormat.R_FORMAT,
                "000000 fffff sssss 00000 00000 100100",
                new SimulationCode() {
                    public void simulate(ProgramStatement statement)
                        throws ProcessingException {

                        int[] operands = statement.getOperands();

                        int power = Math.max(0,
                            RegisterFile.getValue(operands[0]));

                        int health = RegisterFile.getValue(operands[1]);

                        int roll = random.nextInt(100);
                        int damage;

                        if (roll < 25) {

                            damage = (int) (power * 2.5);

                            SystemIO.printString(
                                "BLACK FLASH!\n");

                        } else {

                            damage = power;

                            SystemIO.printString(
                                "Normal attack!\n");
                        }

                        RegisterFile.updateRegister(
                            operands[1], Math.max(0, health - damage));

                        SystemIO.printString(
                            "Damage dealt: " + damage + "\n");
                    }
                }));

        // 12. Boogie Woogie - Todo
        instructionList.add(
            new BasicInstruction("boogiewoogie $t1,$t2",
                "Boogie Woogie: Swap the values of two registers",
                BasicInstructionFormat.R_FORMAT,
                "000000 fffff sssss 00000 00000 100101",
                new SimulationCode() {
                    public void simulate(ProgramStatement statement)
                        throws ProcessingException {

                        int[] operands = statement.getOperands();

                        int first = RegisterFile.getValue(operands[0]);
                        int second = RegisterFile.getValue(operands[1]);

                        RegisterFile.updateRegister(operands[0], second);
                        RegisterFile.updateRegister(operands[1], first);

                        SystemIO.printString(
                            "CLAP! Boogie Woogie activated!\n");
                    }
                }));

        // 13. Copy - Yuta
        instructionList.add(
            new BasicInstruction("copy $t1,$t2",
                "Copy: Copy the second register into the first",
                BasicInstructionFormat.R_FORMAT,
                "000000 fffff sssss 00000 00000 100110",
                new SimulationCode() {
                    public void simulate(ProgramStatement statement)
                        throws ProcessingException {

                        int[] operands = statement.getOperands();

                        int technique = RegisterFile.getValue(operands[1]);

                        RegisterFile.updateRegister(
                            operands[0], technique);

                        SystemIO.printString(
                            "Yuta copied a technique!\n");
                    }
                }));

        // 14. Rika - Yuta
        instructionList.add(
            new BasicInstruction("rika $t1,$t2",
                "Rika: Transfer up to 50 cursed energy",
                BasicInstructionFormat.R_FORMAT,
                "000000 fffff sssss 00000 00000 100111",
                new SimulationCode() {
                    public void simulate(ProgramStatement statement)
                        throws ProcessingException {

                        int[] operands = statement.getOperands();

                        int yuta = RegisterFile.getValue(operands[0]);
                        int rika = RegisterFile.getValue(operands[1]);

                        int transfer = Math.min(50, Math.max(0, rika));

                        if (operands[0] != operands[1]) {

                            RegisterFile.updateRegister(
                                operands[0], yuta + transfer);

                            RegisterFile.updateRegister(
                                operands[1], rika - transfer);

                            SystemIO.printString(
                                "Rika transferred " + transfer
                                + " cursed energy!\n");

                        } else {

                            SystemIO.printString(
                                "Rika requires two distinct registers!\n");
                        }
                    }
                }));

                        // 15. Idle Transfiguration - Mahito
        instructionList.add(
            new BasicInstruction("transfigure $t1,$t2",
                "Idle Transfiguration: Consume 30 energy to deal 40 damage",
                BasicInstructionFormat.R_FORMAT,
                "000000 fffff sssss 00000 00000 101000",
                new SimulationCode() {
                    public void simulate(ProgramStatement statement)
                        throws ProcessingException {

                        int[] operands = statement.getOperands();

                        int energy = RegisterFile.getValue(operands[0]);
                        int health = RegisterFile.getValue(operands[1]);

                        if (energy >= 30) {

                            RegisterFile.updateRegister(
                                operands[0], energy - 30);

                            RegisterFile.updateRegister(
                                operands[1], Math.max(0, health - 40));

                            SystemIO.printString(
                                "Mahito used Idle Transfiguration!\n");

                        } else {

                            SystemIO.printString(
                                "Insufficient cursed energy!\n");
                        }
                    }
                }));

        // 16. Defeated
        instructionList.add(
            new BasicInstruction("defeated $t1,label",
                "Defeated: Branch if health is zero or below",
                BasicInstructionFormat.I_BRANCH_FORMAT,
                "000101 fffff 00000 ssssssssssssssss",
                new SimulationCode() {
                    public void simulate(ProgramStatement statement)
                        throws ProcessingException {

                        int[] operands = statement.getOperands();

                        int health = RegisterFile.getValue(operands[0]);

                        if (health <= 0) {
                            Globals.instructionSet.processBranch(
                                operands[1]);
                        }
                    }
                }));
    }
}