package com.hxsay.device.utils;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

// 图遍历工具类
class GraphTraversal {
    // 深度优先搜索
    public static void dfs(Graphic start) {
        Set<Graphic> visited = new HashSet<>();
        dfsHelper(start, visited);
    }

    private static void dfsHelper(Graphic current, Set<Graphic> visited) {
        if (visited.contains(current)) {
            return;
        }
        visited.add(current);
        System.out.println("Visited: " + current);
        for (Connection connection : current.getConnections()) {
            Graphic neighbor = connection.getTarget();
            dfsHelper(neighbor, visited);
        }
    }

    // 广度优先搜索
    public static void bfs(Graphic start) {
        Set<Graphic> visited = new HashSet<>();
        Queue<Graphic> queue = new LinkedList<>();
        queue.add(start);
        visited.add(start);

        while (!queue.isEmpty()) {
            Graphic current = queue.poll();
            System.out.println("Visited: " + current);
            for (Connection connection : current.getConnections()) {
                Graphic neighbor = connection.getTarget();
                if (!visited.contains(neighbor)) {
                    queue.add(neighbor);
                    visited.add(neighbor);
                }
            }
        }
    }
}