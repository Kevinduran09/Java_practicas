package com.kevin.estructuras.ejercicos_arboles;

import java.util.ArrayList;
import java.util.List;

/*
─────────────────────────────────────────────────────────────
📘 PROBLEMA: El Guardián del Camino

Debes encontrar el camino desde la raíz hasta un nodo con valor
`target`. Si no existe, devuelve una lista vacía.

──────────────────────
🔍 EJEMPLOS DE PRUEBA:
──────────────────────

Árbol:
        5
      /   \
     3     8
    / \   / \
   1  4  7   9

Entrada:
target = 7
Salida:
[5, 8, 7]

Entrada:
target = 10
Salida:
[]

Entrada:
target = 1
Salida:
[5, 3, 1]

─────────────────────────────────────────────────────────────
 */
public class problema2 {

    public static List<Integer> pathToNode(TreeNode root, int target) {
        List<Integer> camino = new ArrayList<>();

        if (dfs(root, target, camino)) {
            return camino;
        }
        return new ArrayList<>();
    }

    public static boolean dfs(TreeNode root, int target, List<Integer> camino) {

        if (root == null) {
            return false;
        }

        camino.add(root.val);

        if (root.val == target) {
            return true;
        }

        if (dfs(root.left, target, camino)) {
            return true;
        }
        if (dfs(root.right, target, camino)) {
            return true;
        }

        camino.remove(camino.size() - 1);
        return false;
    }

    public static void main(String[] args) {

        TreeNode root = new TreeNode(5);
        root.left = new TreeNode(3);
        root.right = new TreeNode(8);
        root.left.left = new TreeNode(1);
        root.left.right = new TreeNode(4);
        root.right.left = new TreeNode(7);
        root.right.right = new TreeNode(9);

        System.out.println(pathToNode(root, 7));  // [5, 8, 7]
        System.out.println(pathToNode(root, 1));  // [5, 3, 1]
        System.out.println(pathToNode(root, 4));  // [5, 3, 4]
        System.out.println(pathToNode(root, 10)); // []
    }

}
