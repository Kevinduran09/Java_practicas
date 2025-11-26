package com.kevin.estructuras.ejercicos_arboles;

/*
─────────────────────────────────────────────────────────────
📘 EJERCICIO 3 – El Árbol Juez (Validar si es un BST)

INSTRUCCIONES:

Un Árbol Juez solo considera "válidos" a los árboles que cumplen
las reglas de un Árbol Binario de Búsqueda (BST):

1. Para cada nodo:
   - Todos los valores del subárbol izquierdo son estrictamente menores.
   - Todos los valores del subárbol derecho son estrictamente mayores.

2. Esta regla se debe mantener para TODOS los niveles del árbol,
   no solo para los hijos directos.

TU TAREA:
Implementar la función guía:

    public static boolean isValidBST(TreeNode root)

que devuelva:
- true  → si el árbol cumple con las reglas de BST
- false → si NO cumple

──────────────────────
🔍 EJEMPLOS DE VALIDACIÓN:
──────────────────────

Ejemplo 1 (BST válido):
        2
       / \
      1   3

isValidBST(root) → true

Ejemplo 2 (NO es BST):
        5
       / \
      1   4
         / \
        3   6

Aquí 3 está en el subárbol derecho de 5 pero es menor que 5,
por lo tanto NO cumple las reglas.

isValidBST(root) → false

Ejemplo 3:
Árbol vacío (root = null)

isValidBST(null) → true

─────────────────────────────────────────────────────────────
TU RETO:
1. Completar el cuerpo de isValidBST usando una función auxiliar
   con límites (min, max), o usando inorden estrictamente creciente.
2. Ejecutar el main y comprobar que los resultados coincidan con
   los esperados.
─────────────────────────────────────────────────────────────
 */
class TreeNode {

    int val;
    TreeNode left, right;

    TreeNode(int x) {
        val = x;
    }
}

public class problema3 {

    // ─────────────────────────────
    // 🧭 FUNCIÓN GUÍA A IMPLEMENTAR
    // ─────────────────────────────
    public static boolean isValidBST(TreeNode root) {
        if (root == null) {
            return true;
        }

        if (root.left != null && root.val < root.left.val) {
            return false;
        }

        if (root.right != null && root.val > root.right.val) {
            return false;
        }

        return isValidBST(root.left) && isValidBST(root.right);
    }

    // ─────────────────────────────
    // 🧪 MAIN CON CASOS DE VALIDACIÓN
    // ─────────────────────────────
    public static void main(String[] args) {
        // Caso 1: BST válido
        //      2
        //     / \
        //    1   3
        TreeNode a = new TreeNode(2);
        a.left = new TreeNode(1);
        a.right = new TreeNode(3);

        // Caso 2: NO es BST
        //      5
        //     / \
        //    1   4
        //       / \
        //      3   6
        TreeNode b = new TreeNode(5);
        b.left = new TreeNode(1);
        b.right = new TreeNode(4);
        b.right.left = new TreeNode(3);
        b.right.right = new TreeNode(6);

        // Caso 3: Árbol vacío
        TreeNode c = null;

        System.out.println("Caso 1 (esperado: true)  → " + isValidBST(a));
        System.out.println("Caso 2 (esperado: false) → " + isValidBST(b));
        System.out.println("Caso 3 (esperado: true)  → " + isValidBST(c));
    }
}
