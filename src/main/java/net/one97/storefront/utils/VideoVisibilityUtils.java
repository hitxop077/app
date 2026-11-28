package net.one97.storefront.utils;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.HashMap;
import kotlin.Metadata;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010\f\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u0018\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u000f\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u0018\u0010\u000f\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\u0010\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\u0010\u0010\u0014\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\u0018\u0010\u0015\u001a\u00020\u00162\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0017\u001a\u00020\u000eJ\u0018\u0010\u0018\u001a\u00020\u00162\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0019\u001a\u00020\u000eJ\u0010\u0010\u001a\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\u0010\u0010\u001b\u001a\u00020\u00162\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\u0010\u0010\u001c\u001a\u00020\u00162\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lnet/one97/storefront/utils/VideoVisibilityUtils;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "DEFAULT_WIDGET_VISIBILITY", "", "getVisibilityPercentage", "", SFConstants.VIEW, "Landroid/view/View;", "getVisibleWidthPercentage", "isHorizontalScroll", "", "isAboveVisibilityThreshold", "wasPausedDueToScroll", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "isMrcCompliant", "isViewHolderAttached", "setMrcCompliant", "", "isCompliant", "setViewHolderAttached", "isAttached", "canAutoResume", "clearPauseReason", "setPausedByScroll", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VideoVisibilityUtils {
    public static final int $stable = 0;
    public static final int DEFAULT_WIDGET_VISIBILITY = 50;
    public static final VideoVisibilityUtils INSTANCE = new VideoVisibilityUtils();
    private static final String TAG = "VideoVisibilityUtils";

    private VideoVisibilityUtils() {
    }

    public final boolean canAutoResume(Item item) {
        Object videoStateFromKey = item != null ? item.getVideoStateFromKey(SFConstants.VIDEO_STATE_KEYS.PAUSED_REASON) : null;
        SFConstants.VIDEO_PAUSED_BY video_paused_by = videoStateFromKey instanceof SFConstants.VIDEO_PAUSED_BY ? (SFConstants.VIDEO_PAUSED_BY) videoStateFromKey : null;
        return video_paused_by == null || video_paused_by == SFConstants.VIDEO_PAUSED_BY.VIEW_DETACH;
    }

    public final void clearPauseReason(Item item) {
        HashMap<Object, Object> stateMap;
        if (item == null || (stateMap = item.getStateMap()) == null) {
            return;
        }
        stateMap.remove(SFConstants.VIDEO_STATE_KEYS.PAUSED_REASON);
    }

    public final double getVisibilityPercentage(View view) {
        return WidgetUtil.INSTANCE.getVisibleHeightPercentage(view);
    }

    public final double getVisibleWidthPercentage(View view) {
        if (view == null || !view.isAttachedToWindow()) {
            return 0.0d;
        }
        Rect rect = new Rect();
        boolean localVisibleRect = view.getLocalVisibleRect(rect);
        double dWidth = rect.width();
        int measuredWidth = view.getMeasuredWidth();
        if (measuredWidth <= 0) {
            return 0.0d;
        }
        int left = view.getLeft();
        int right = view.getRight();
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null && localVisibleRect) {
            int width = viewGroup.getWidth();
            if (right <= 0 || left >= width) {
                return 0.0d;
            }
        }
        double d10 = (dWidth / ((double) measuredWidth)) * ((double) 100);
        if (localVisibleRect) {
            return d10;
        }
        return 0.0d;
    }

    public final boolean isAboveVisibilityThreshold(View view) {
        return getVisibilityPercentage(view) >= 50.0d;
    }

    public final boolean isMrcCompliant(Item item) {
        Object videoStateFromKey = item != null ? item.getVideoStateFromKey(SFConstants.VIDEO_STATE_KEYS.IS_MRC_COMPLIANT) : null;
        Boolean bool = videoStateFromKey instanceof Boolean ? (Boolean) videoStateFromKey : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean isViewHolderAttached(Item item) {
        Object videoStateFromKey = item != null ? item.getVideoStateFromKey(SFConstants.VIDEO_STATE_KEYS.VH_ATTACHED_TO_WINDOW) : null;
        Boolean bool = videoStateFromKey instanceof Boolean ? (Boolean) videoStateFromKey : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final void setMrcCompliant(Item item, boolean isCompliant) {
        if (item != null) {
            item.setVideoState(SFConstants.VIDEO_STATE_KEYS.IS_MRC_COMPLIANT, Boolean.valueOf(isCompliant));
        }
    }

    public final void setPausedByScroll(Item item) {
        if (item != null) {
            item.setVideoState(SFConstants.VIDEO_STATE_KEYS.PAUSED_REASON, SFConstants.VIDEO_PAUSED_BY.VIEW_DETACH);
        }
    }

    public final void setViewHolderAttached(Item item, boolean isAttached) {
        if (item != null) {
            item.setVideoState(SFConstants.VIDEO_STATE_KEYS.VH_ATTACHED_TO_WINDOW, Boolean.valueOf(isAttached));
        }
    }

    public final boolean wasPausedDueToScroll(Item item) {
        Object videoStateFromKey = item != null ? item.getVideoStateFromKey(SFConstants.VIDEO_STATE_KEYS.PAUSED_REASON) : null;
        return (videoStateFromKey instanceof SFConstants.VIDEO_PAUSED_BY ? (SFConstants.VIDEO_PAUSED_BY) videoStateFromKey : null) == SFConstants.VIDEO_PAUSED_BY.VIEW_DETACH;
    }

    public final double getVisibilityPercentage(View view, boolean isHorizontalScroll) {
        return isHorizontalScroll ? getVisibleWidthPercentage(view) : getVisibilityPercentage(view);
    }

    public final boolean isAboveVisibilityThreshold(View view, boolean isHorizontalScroll) {
        return getVisibilityPercentage(view, isHorizontalScroll) >= 50.0d;
    }
}
