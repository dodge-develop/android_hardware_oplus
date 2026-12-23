package com.oplus.util;

public final class OplusTypeCastingHelper {
    @SuppressWarnings("unchecked")
    public static <T> T typeCasting(Class<T> type, Object obj) {
        if (obj != null && type != null && type.isInstance(obj)) {
            return (T) obj;
        }
        return null;
    }
}
