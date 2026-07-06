package com.example.dormitory.enums;

public enum NoteType {
    USER_GROUP("使用人群"),
    EQUIPMENT("配套物件"),
    LAYOUT("布局说明");

    private final String description;

    NoteType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public static NoteType fromDescription(String description) {
        for (NoteType type : NoteType.values()) {
            if (type.description.equals(description)) {
                return type;
            }
        }
        throw new IllegalArgumentException("Unknown note type: " + description);
    }
}