package com.dauphine.blogger.dto;

import java.util.UUID;

public record PostRequest(String title, String content, UUID categoryId) {
}