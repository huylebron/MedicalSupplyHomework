package com.example.medicalsuppliesmanagement.common.constants;

public class ApiMessage {

    private ApiMessage() {
    }

    public static final String SUCCESS = "Success";
    public static final String CREATED = "Created successfully";
    public static final String UPDATED = "Updated successfully";
    public static final String DELETED = "Deleted successfully";

    public static final String INVALID_REQUEST = "Invalid request";
    public static final String VALIDATION_FAILED = "Validation failed";

    public static final String SUPPLY_NOT_FOUND = "Không tìm thấy vật tư";
    public static final String SUPPLY_ALREADY_DELETED = "Vật tư đã bị xóa hoặc không tồn tại";
    public static final String INSUFFICIENT_STOCK = "Số lượng tồn kho không đủ để xuất";
    public static final String NO_TRANSACTION_DATA = "Chưa có dữ liệu giao dịch để thống kê";

    public static final String FORBIDDEN_UPDATE_FIELDS = "Request body không được chứa các trường bị cấm: id, quantity";

}
