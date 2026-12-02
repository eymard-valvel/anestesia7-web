package anestesia7;

import java.util.List;

public record ExecutionResponse(
        boolean success,
        String output,
        String trace,
        List<ErrorDetail> errors,
        TreeNode parseTree) {}