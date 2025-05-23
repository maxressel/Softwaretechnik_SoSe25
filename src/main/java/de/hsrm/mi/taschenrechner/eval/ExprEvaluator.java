package de.hsrm.mi.taschenrechner.eval;

public interface ExprEvaluator {
	public double evaluate(String expr) throws ExprException;
}
