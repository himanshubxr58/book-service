       package com.library.book.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name ="Book")
@Data

public class BookEntity {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
private String title;
private String author;
private String category;
private boolean available;

}

import java.io.*;
import java.util.*;

class Main {

    static int m, n;
    static char[][] matrix;
    static boolean[][] visited;

    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        // Read target string
        String target = br.readLine().trim();

        // Read rows and columns
        m = Integer.parseInt(br.readLine().trim());
        n = Integer.parseInt(br.readLine().trim());

        matrix = new char[m][n];

        // Read matrix
        for (int i = 0; i < m; i++) {
            String[] parts = br.readLine().trim().split(" ");
            for (int j = 0; j < n; j++) {
                matrix[i][j] = parts[j].charAt(0);
            }
        }

        int result = search_in_matrix(matrix, target);
        System.out.print(result);   // Print only 0 or 1
    }

    public static int search_in_matrix(char[][] mat, String target) {
        if (target.length() == 0) return 1;

        visited = new boolean[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (dfs(i, j, 0, target)) {
                    return 1;
                }
            }
        }
        return 0;
    }

    private static boolean dfs(int i, int j, int index, String target) {

        if (index == target.length()) {
            return true;
        }

        // Boundary checks
        if (i < 0 || i >= m || j < 0 || j >= n || visited[i][j]) {
            return false;
        }

        char current = matrix[i][j];
        char needed = target.charAt(index);

        // Character match or wildcard '?'
        if (current != '?' && current != needed) {
            return false;
        }

        visited[i][j] = true;

        // Move in 4 directions
        boolean found =
                dfs(i + 1, j, index + 1, target) ||
                dfs(i - 1, j, index + 1, target) ||
                dfs(i, j + 1, index + 1, target) ||
                dfs(i, j - 1, index + 1, target);

        // Backtrack
        visited[i][j] = false;

        return found;
    }
}

