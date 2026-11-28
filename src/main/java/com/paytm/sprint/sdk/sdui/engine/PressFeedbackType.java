package com.paytm.sprint.sdk.sdui.engine;

import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;
import net.one97.storefront.utils.ItemViewHolderFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/PressFeedbackType;", "", "<init>", "(Ljava/lang/String;I)V", "SURFACE", "CONTENT", "CARD", "NONE", "Companion", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum PressFeedbackType {
    SURFACE,
    CONTENT,
    CARD,
    NONE;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Set<String> NON_REACTING_TYPES = SetsKt.setOf((Object[]) new String[]{"textField", "searchBar", "checkbox", "switch", "tabs", "divider", "spacer", "linearProgress", "circularProgress"});
    private static final Set<String> SURFACE_TYPES = SetsKt.setOf((Object[]) new String[]{"box", "row", "column", BaseViewModel.PaymentType.CARD, "image", ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON, "lazyList", "lazyGrid", "dialog", "bottomSheet", "collapsingLayout", "topBar", "custom"});

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J(\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/PressFeedbackType$Companion;", "", "<init>", "()V", "fromJson", "Lcom/paytm/sprint/sdk/sdui/engine/PressFeedbackType;", "raw", "", "NON_REACTING_TYPES", "", "getNON_REACTING_TYPES", "()Ljava/util/Set;", "SURFACE_TYPES", "getSURFACE_TYPES", "infer", "componentType", "isRowRoot", "", "hasAuthoredColor", "hasBackground", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final PressFeedbackType fromJson(String raw) {
            String lowerCase;
            String string;
            if (raw == null || (string = StringsKt.trim((CharSequence) raw).toString()) == null) {
                lowerCase = null;
            } else {
                lowerCase = string.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            }
            if (lowerCase != null) {
                switch (lowerCase.hashCode()) {
                    case -1853231955:
                        if (lowerCase.equals("surface")) {
                            return PressFeedbackType.SURFACE;
                        }
                        break;
                    case 3046160:
                        if (lowerCase.equals(BaseViewModel.PaymentType.CARD)) {
                            return PressFeedbackType.CARD;
                        }
                        break;
                    case 3387192:
                        if (lowerCase.equals("none")) {
                            return PressFeedbackType.NONE;
                        }
                        break;
                    case 951530617:
                        if (lowerCase.equals("content")) {
                            return PressFeedbackType.CONTENT;
                        }
                        break;
                }
            }
            return null;
        }

        public final Set<String> getNON_REACTING_TYPES() {
            return PressFeedbackType.NON_REACTING_TYPES;
        }

        public final Set<String> getSURFACE_TYPES() {
            return PressFeedbackType.SURFACE_TYPES;
        }

        public final PressFeedbackType infer(String componentType, boolean isRowRoot, boolean hasAuthoredColor, boolean hasBackground) {
            if (CollectionsKt.contains(getNON_REACTING_TYPES(), componentType)) {
                return PressFeedbackType.NONE;
            }
            if (isRowRoot) {
                return PressFeedbackType.SURFACE;
            }
            if (hasAuthoredColor || hasBackground) {
                return PressFeedbackType.SURFACE;
            }
            return CollectionsKt.contains(getSURFACE_TYPES(), componentType) ? PressFeedbackType.SURFACE : PressFeedbackType.CONTENT;
        }

        private Companion() {
        }
    }

    public static EnumEntries<PressFeedbackType> getEntries() {
        return $ENTRIES;
    }
}
