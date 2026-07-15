package com.growthdummy.demo;

import java.util.List;

/** Extra helper (build variant 5). */
public final class HelpdeskStats {

    private HelpdeskStats() {
    }

    public static int count(List<Helpdesk> items) {
        return items == null ? 0 : items.size();
    }
}
