package com.paytm.sprint.sdk.analytics;

import kotlin.Metadata;
import net.one97.paytm.nativesdk.common.model.SdkException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0014\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/paytm/sprint/sdk/analytics/SprintAnalyticsEvents;", "", "<init>", "()V", "SCREEN_VIEW", "", "SCREEN_LOAD_START", "SCREEN_LOAD_COMPLETE", "SCREEN_LOAD_ERROR", "SCREEN_CACHE_HIT", "SCREEN_CACHE_MISS", "ACTION_CLICK", "ACTION_SUBMIT", "ACTION_NAVIGATE", "ACTION_VALIDATE", "ACTION_VALIDATE_ERROR", "NETWORK_REQUEST", "NETWORK_SUCCESS", SdkException.NETWORK_ERROR, "NETWORK_RETRY", "CACHE_HIT", "CACHE_MISS", "CACHE_UPDATE", "RENDER_CYCLE", "COMPONENT_PARSE", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SprintAnalyticsEvents {
    public static final int $stable = 0;
    public static final String ACTION_CLICK = "sprint_action_click";
    public static final String ACTION_NAVIGATE = "sprint_action_navigate";
    public static final String ACTION_SUBMIT = "sprint_action_submit";
    public static final String ACTION_VALIDATE = "sprint_action_validate";
    public static final String ACTION_VALIDATE_ERROR = "sprint_action_validate_error";
    public static final String CACHE_HIT = "sprint_cache_hit";
    public static final String CACHE_MISS = "sprint_cache_miss";
    public static final String CACHE_UPDATE = "sprint_cache_update";
    public static final String COMPONENT_PARSE = "sprint_component_parse";
    public static final SprintAnalyticsEvents INSTANCE = new SprintAnalyticsEvents();
    public static final String NETWORK_ERROR = "sprint_network_error";
    public static final String NETWORK_REQUEST = "sprint_network_request";
    public static final String NETWORK_RETRY = "sprint_network_retry";
    public static final String NETWORK_SUCCESS = "sprint_network_success";
    public static final String RENDER_CYCLE = "sprint_render_cycle";
    public static final String SCREEN_CACHE_HIT = "sprint_screen_cache_hit";
    public static final String SCREEN_CACHE_MISS = "sprint_screen_cache_miss";
    public static final String SCREEN_LOAD_COMPLETE = "sprint_screen_load_complete";
    public static final String SCREEN_LOAD_ERROR = "sprint_screen_load_error";
    public static final String SCREEN_LOAD_START = "sprint_screen_load_start";
    public static final String SCREEN_VIEW = "sprint_screen_view";

    private SprintAnalyticsEvents() {
    }
}
