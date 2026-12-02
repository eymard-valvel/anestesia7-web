package anestesia7;

import java.util.List;

public record TreeNode(String label, String kind, int line, int column, List<TreeNode> children) {}