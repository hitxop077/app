package com.paytm.sprint.sdk.analytics;

import com.paytmbank.walletnew.passbook.utility.PassbookAppUtils;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0015\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/paytm/sprint/sdk/analytics/SprintAnalyticsParams;", "", "<init>", "()V", "SCREEN_NAME", "", "SCREEN_CLASS", "LAYOUT_URL", "DATA_URL", "ACTION_TYPE", "ACTION_ID", "COMPONENT_ID", "FORM_ID", PassbookAppUtils.TYPE_URL, "METHOD", "STATUS_CODE", "DURATION_MS", "RETRY_ATTEMPT", "CACHE_TYPE", "CACHE_KEY", Ac.RFQ3AA8.GTM_KEY_ERROR_MESSAGE, "ERROR_TYPE", "ERROR_STACK", "RENDER_CYCLE", "COMPONENT_COUNT", "PARSE_DURATION_MS", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SprintAnalyticsParams {
    public static final int $stable = 0;
    public static final String ACTION_ID = "action_id";
    public static final String ACTION_TYPE = "action_type";
    public static final String CACHE_KEY = "cache_key";
    public static final String CACHE_TYPE = "cache_type";
    public static final String COMPONENT_COUNT = "component_count";
    public static final String COMPONENT_ID = "component_id";
    public static final String DATA_URL = "data_url";
    public static final String DURATION_MS = "duration_ms";
    public static final String ERROR_MESSAGE = "error_message";
    public static final String ERROR_STACK = "error_stack";
    public static final String ERROR_TYPE = "error_type";
    public static final String FORM_ID = "form_id";
    public static final SprintAnalyticsParams INSTANCE = new SprintAnalyticsParams();
    public static final String LAYOUT_URL = "layout_url";
    public static final String METHOD = "method";
    public static final String PARSE_DURATION_MS = "parse_duration_ms";
    public static final String RENDER_CYCLE = "render_cycle";
    public static final String RETRY_ATTEMPT = "retry_attempt";
    public static final String SCREEN_CLASS = "screen_class";
    public static final String SCREEN_NAME = "screen_name";
    public static final String STATUS_CODE = "status_code";
    public static final String URL = "url";

    private SprintAnalyticsParams() {
    }
}
