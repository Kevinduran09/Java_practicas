package com.kevin.estructuras.ejercicos_arboles;

/*
─────────────────────────────────────────────────────────────
📘 PROBLEMA: El Árbol Parlatino

Cuenta la leyenda que existe un árbol llamado “El Parlatino”.
Cuando le haces una pregunta, él responde… pero responde al revés.

Tu misión es tomar un Árbol Binario NORMAL y transformarlo en 
su versión "Parlatina", es decir, invertir los hijos de cada nodo:

    Entrada:
            4
          /   \
         2     7
        / \   / \
       1  3  6  9

    Salida esperada:
            4
          /   \
         7     2
        / \   / \
       9  6  3  1

REQUISITOS:
- Debes invertir *todos* los niveles del árbol.
- Usa recursión (aunque lo puedes intentar con stack).
- Si root es null, devuelve null.
─────────────────────────────────────────────────────────────
 */
class TreeNode {

    int val;
    TreeNode left, right;

    TreeNode(int x) {
        val = x;
    }
}

public class problema1 {

    public static TreeNode invertTree(TreeNode root) {
        // TODO: implementar

        if (root == null) {
            return root;
        }

        TreeNode left = invertTree(root.left);
        TreeNode right = invertTree(root.right);

        root.left = right;
        root.right = left;

        return root;
    }

    public static void main(String[] args) {
        // Árbol original:
        //        4
        //      /   \
        //     2     7
        //    / \   / \
        //   1  3  6  9
        TreeNode root = new TreeNode(4);
        root.left = new TreeNode(2);
        root.right = new TreeNode(7);
        root.left.left = new TreeNode(1);
        root.left.right = new TreeNode(3);
        root.right.left = new TreeNode(6);
        root.right.right = new TreeNode(9);

        TreeNode res = invertTree(root);
        System.out.println("Árbol invertido (preorder):");
        printPre(res);
    }

    static void printPre(TreeNode n) {
        if (n == null) {
            return;
        }
        System.out.print(n.val + " ");
        printPre(n.left);
        printPre(n.right);
    }

}
