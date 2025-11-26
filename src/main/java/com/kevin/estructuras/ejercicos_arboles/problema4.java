package com.kevin.estructuras.ejercicos_arboles;


/*
─────────────────────────────────────────────────────────────
📘 EJERCICIO 4 – El Árbol de las Sombras (Altura del Árbol)

INSTRUCCIONES:

En el bosque encantado existe el “Árbol de las Sombras”.
La cantidad de sombra que proyecta depende de su ALTURA.

La altura de un Árbol Binario se define como:

- Si el árbol está vacío → altura = 0
- Si solo existe la raíz → altura = 1
- En general:
        altura = 1 + max(altura(subárbol izquierdo), 
                         altura(subárbol derecho))

TU TAREA:
Implementar la función guía:

    public static int maxDepth(TreeNode root)

que devuelva la ALTURA del árbol.

──────────────────────
🔍 EJEMPLOS DE VALIDACIÓN:
──────────────────────

Ejemplo 1:
        3
       / \
      9   20
          / \
         15  7

maxDepth(root) → 3

Ejemplo 2:
    1
     \
      2
       \
        3

maxDepth(root) → 3

Ejemplo 3:
root = null

maxDepth(root) → 0

─────────────────────────────────────────────────────────────
TU RETO:
1. Implementa maxDepth de forma recursiva.
2. Asegúrate de que los casos de validación impriman
   exactamente los valores esperados.
─────────────────────────────────────────────────────────────
 */
class TreeNode {

    int val;
    TreeNode left, right;

    TreeNode(int x) {
        val = x;
    }
}

public class problema4 {

    // ─────────────────────────────
    // 🧭 FUNCIÓN GUÍA A IMPLEMENTAR
    // ─────────────────────────────
    public static int maxDepth(TreeNode root) {
        // TODO: implementar la altura usando recursión
        // Pista: si root es null, devuelve 0
        // Si no: devuelve 1 + max(altura izquierda, altura derecha)

        if (root == null) {
            return 0;
        }

        return 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
    }

    // ─────────────────────────────
    // 🧪 MAIN CON CASOS DE VALIDACIÓN
    // ─────────────────────────────
    public static void main(String[] args) {

        // Caso 1:
        //        3
        //       / \
        //      9   20
        //          / \
        //         15  7
        TreeNode a = new TreeNode(3);
        a.left = new TreeNode(9);
        a.right = new TreeNode(20);
        a.right.left = new TreeNode(15);
        a.right.right = new TreeNode(7);

        // Caso 2:
        //    1
        //     \
        //      2
        //       \
        //        3
        TreeNode b = new TreeNode(1);
        b.right = new TreeNode(2);
        b.right.right = new TreeNode(3);

        // Caso 3: árbol vacío
        TreeNode c = null;

        System.out.println("Caso 1 (esperado: 3) → " + maxDepth(a));
        System.out.println("Caso 2 (esperado: 3) → " + maxDepth(b));
        System.out.println("Caso 3 (esperado: 0) → " + maxDepth(c));
    }
}

