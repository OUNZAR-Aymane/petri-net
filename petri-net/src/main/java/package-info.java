/**
 * Core classes implementing a basic Petri Net model.
 *
 * This package defines the fundamental building blocks of a Petri Net:
 * <ul>
 *     <li>Place — stores tokens</li>
 *     <li>Transition — fires when input conditions are satisfied</li>
 *     <li>Arc, InArc, OutArc — connect places and transitions</li>
 *     <li>Optional extensions — InhibitorArc and ResetArc</li>
 * </ul>
 *
 * Features:
 * <ul>
 *     <li>Token encapsulation and safety checks</li>
 *     <li>Polymorphic arc behavior</li>
 *     <li>Support for fireability check (isEnabled) and firing logic</li>
 * </ul>
 *
 * This package follows the final UML design and extends it with optional arc types.
 */
package main.java;
