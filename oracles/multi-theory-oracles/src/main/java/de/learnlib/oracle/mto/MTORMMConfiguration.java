package de.learnlib.oracle.mto;

import java.util.Collection;

import de.learnlib.data.Configuration;
import de.learnlib.data.SymbolicSuffixRestrictionBuilder;
import de.learnlib.oracle.MembershipOracle;
import de.learnlib.oracle.SDTLogicOracle;
import de.learnlib.oracle.TreeOracle;
import de.learnlib.query.Query;
import de.learnlib.theory.Theories;
import de.learnlib.theory.restriction.SymbolicSuffixRestrictionBuilderImpl;
import gov.nasa.jpf.constraints.api.ConstraintSolver;
import net.automatalib.automaton.ra.RegisterMealyMachine;
import net.automatalib.data.Constants;
import net.automatalib.symbol.data.ParameterizedSymbol;
import net.automatalib.symbol.data.SymbolInstance;
import net.automatalib.ts.output.MealyTransitionSystem;
import net.automatalib.word.Word;

public class MTORMMConfiguration<I extends ParameterizedSymbol, O extends ParameterizedSymbol>
        implements Configuration<I, O, RegisterMealyMachine<?, I, ?, O>> {

    private final MembershipOracle<SymbolInstance<I>, Word<SymbolInstance<O>>> oracle;
    private final Theories theories;
    private final Constants consts;
    private final ConstraintSolver solver;
    private final SymbolicSuffixRestrictionBuilder restrictionBuilder;

    public MTORMMConfiguration(MembershipOracle<SymbolInstance<I>, Word<SymbolInstance<O>>> oracle,
                               Constants consts,
                               Theories theories,
                               ConstraintSolver solver) {
        this(oracle, consts, theories, solver, new SymbolicSuffixRestrictionBuilderImpl(consts, theories));
    }

    public MTORMMConfiguration(MembershipOracle<SymbolInstance<I>, Word<SymbolInstance<O>>> oracle,
                               Constants consts,
                               Theories theories,
                               ConstraintSolver solver,
                               SymbolicSuffixRestrictionBuilder restrictionBuilder) {
        this.oracle = oracle;
        this.theories = theories;
        this.consts = consts;
        this.solver = solver;
        this.restrictionBuilder = restrictionBuilder;
    }

    @Override
    public Constants getConstants() {
        return consts;
    }

    public TreeOracle<I, O> getTreeOracle() {
        return new MultiTheoryTreeOracleRMM<>(oracle, theories, consts, solver, restrictionBuilder);
    }

    @Override
    public TreeOracle<I, O> getHypothesisOracle(RegisterMealyMachine<?, I, ?, O> hypothesis) {
        return new MultiTheoryTreeOracleRMM<>(new Wrapper<>(hypothesis), theories, consts, solver, restrictionBuilder);
    }

    @Override
    public SDTLogicOracle getLogicOracle() {
        return new MultiTheorySDTLogicOracle(consts, solver);
    }

    @Override
    public ConstraintSolver getSolver() {
        return solver;
    }

    private static class Wrapper<I extends ParameterizedSymbol, O extends ParameterizedSymbol>
            implements MembershipOracle<SymbolInstance<I>, Word<SymbolInstance<O>>> {

        private final RegisterMealyMachine<?, I, ?, O> hypothesis;

        public Wrapper(RegisterMealyMachine<?, I, ?, O> hypothesis) {
            this.hypothesis = hypothesis;
        }

        @Override
        public void processQueries(Collection<? extends Query<SymbolInstance<I>, Word<SymbolInstance<O>>>> queries) {
            final MealyTransitionSystem<?, SymbolInstance<I>, ?, SymbolInstance<O>> acceptor = hypothesis.getSemantics();
            for (Query<SymbolInstance<I>, Word<SymbolInstance<O>>> q : queries) {
                q.answer(acceptor.computeSuffixOutput(q.getPrefix(), q.getSuffix()));
            }
        }
    }
}
