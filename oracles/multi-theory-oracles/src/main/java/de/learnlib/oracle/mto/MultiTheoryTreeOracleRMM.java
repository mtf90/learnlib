/*
 * Copyright (C) 2014-2025 The LearnLib Contributors
 * This file is part of LearnLib, http://www.learnlib.de/.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package de.learnlib.oracle.mto;

import de.learnlib.data.SDT;
import de.learnlib.data.SDTLeaf;
import de.learnlib.data.SymbolicSuffixRestrictionBuilder;
import de.learnlib.oracle.MembershipOracle;
import de.learnlib.theory.Theories;
import gov.nasa.jpf.constraints.api.ConstraintSolver;
import net.automatalib.data.Constants;
import net.automatalib.symbol.data.ParameterizedSymbol;
import net.automatalib.symbol.data.SymbolInstance;
import net.automatalib.word.Word;

/**
 *
 * @author falk
 */
public class MultiTheoryTreeOracleRMM<I extends ParameterizedSymbol, O extends ParameterizedSymbol> extends MultiTheoryTreeOracle<I, O, Word<SymbolInstance<O>>> {

    public MultiTheoryTreeOracleRMM(MembershipOracle<SymbolInstance<I>, Word<SymbolInstance<O>>> oracle,
                                    Theories teachers,
                                    Constants constants,
                                    ConstraintSolver solver) {
        super(oracle, teachers, constants, solver);
    }

    public MultiTheoryTreeOracleRMM(MembershipOracle<SymbolInstance<I>, Word<SymbolInstance<O>>> oracle,
                                    Theories teachers,
                                    Constants constants,
                                    ConstraintSolver solver,
                                    SymbolicSuffixRestrictionBuilder builder) {
        super(oracle, teachers, constants, solver, builder);
    }

    @Override
    protected SDT<O> createLeaf(Word<SymbolInstance<O>> output) {
        return new SDTLeaf<>(output.lastSymbol().getBaseSymbol());
    }

}
