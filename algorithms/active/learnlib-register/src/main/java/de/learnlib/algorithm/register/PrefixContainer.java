package de.learnlib.algorithm.register;

import de.learnlib.data.RegisterAssignment;
import net.automatalib.automaton.ra.Assignment;
import net.automatalib.data.SymbolicDataValue;
import net.automatalib.data.SymbolicDataValue.Parameter;
import net.automatalib.data.VarMapping;
import net.automatalib.symbol.data.ParameterizedSymbol;
import net.automatalib.symbol.data.SymbolInstance;
import net.automatalib.word.Word;

public interface PrefixContainer<I extends ParameterizedSymbol> {
	Word<SymbolInstance<I>> getPrefix();
	RegisterAssignment getAssignment();
}
