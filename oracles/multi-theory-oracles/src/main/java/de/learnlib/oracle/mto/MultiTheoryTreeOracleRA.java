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

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import de.learnlib.data.Branching;
import de.learnlib.data.DataWords;
import de.learnlib.data.SDT;
import de.learnlib.data.SDTGuard;
import de.learnlib.data.SDTLeaf;
import de.learnlib.data.SuffixValuation;
import de.learnlib.data.SuffixValue;
import de.learnlib.data.SymbolicSuffix;
import de.learnlib.data.SymbolicSuffixRestrictionBuilder;
import de.learnlib.logging.Category;
import de.learnlib.oracle.MembershipOracle;
import de.learnlib.oracle.TreeOracle;
import de.learnlib.oracle.mto.MultiTheoryBranching.Node;
import de.learnlib.query.DefaultQuery;
import de.learnlib.theory.Theories;
import de.learnlib.theory.Theory;
import de.learnlib.theory.guard.AndGuard;
import de.learnlib.theory.guard.TrueGuard;
import de.learnlib.theory.restriction.SymbolicSuffixRestrictionBuilderImpl;
import gov.nasa.jpf.constraints.api.ConstraintSolver;
import net.automatalib.common.util.Pair;
import net.automatalib.data.Constants;
import net.automatalib.data.DataType;
import net.automatalib.data.DataValue;
import net.automatalib.data.Mapping;
import net.automatalib.data.SymbolicDataValue;
import net.automatalib.data.SymbolicDataValueGenerator.ParameterGenerator;
import net.automatalib.symbol.data.ParameterizedSymbol;
import net.automatalib.symbol.data.SymbolInstance;
import net.automatalib.word.Word;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 *
 * @author falk
 */
public class MultiTheoryTreeOracleRA<I extends ParameterizedSymbol> extends MultiTheoryTreeOracle<I, Boolean, Boolean> {

    public MultiTheoryTreeOracleRA(MembershipOracle<SymbolInstance<I>, Boolean> oracle,
                                   Theories teachers,
                                   Constants constants,
                                   ConstraintSolver solver) {
        super(oracle, teachers, constants, solver);
    }

    public MultiTheoryTreeOracleRA(MembershipOracle<SymbolInstance<I>, Boolean> oracle,
                                   Theories teachers,
                                   Constants constants,
                                   ConstraintSolver solver,
                                   SymbolicSuffixRestrictionBuilder builder) {
        super(oracle, teachers, constants, solver, builder);
    }

    @Override
    protected SDT<Boolean> createLeaf(Boolean output) {
        return output ? SDTLeaf.ACCEPTING : SDTLeaf.REJECTING;
    }
}
