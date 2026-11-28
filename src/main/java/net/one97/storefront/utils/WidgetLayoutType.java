package net.one97.storefront.utils;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.modal.sfcommon.MetaLayout;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b#\b\u0086\u0081\u0002\u0018\u0000 '2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001'B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&¨\u0006("}, d2 = {"Lnet/one97/storefront/utils/WidgetLayoutType;", "", "index", "", "layoutName", "", "<init>", "(Ljava/lang/String;IILjava/lang/String;)V", "getIndex", "()I", "getLayoutName", "()Ljava/lang/String;", "LAYOUT_H1_BANNER", "LAYOUT_H1_FULL_BANNER", "LAYOUT_H1_BANNER_FULL_WIDTH_CLASS", "LAYOUT_H1_FULL_BANNER_FULL_WIDTH_CLASS", "LAYOUT_CAROUSEL_BS1_LOW_DIMENTION_IAMGE", "LAYOUT_H1_FULL_BANNER_HOME_BANNER", "LAYOUT_H1_BANNER_HOME_BANNER", "LAYOUT_CAROUSEL_BS1", "LAYOUT_HOME_THIN_BANNER", "LAYOUT_THIN_BANNER", "LAYOUT_BANNER_2", "LAYOUT_BANNER_3", "LAYOUT_BANNER_3XN", "LAYOUT_BANNER_3XN_HOME", "LAYOUT_BANNER_2_FULL_WIDTH_CLASS", "LAYOUT_BANNER_3_FULL_WIDTH_CLASS", "LAYOUT_TYPE_CAROSUEL_ICON_4X", "LAYOUT_TYPE_CASHBACK_OFFER", "LAYOUT_TYPE_SMART_ICON_GROUP_GRID_4XN_NO_BORDER", "LAYOUT_TYPE_SMART_ICON_GROUP_GRID_NO_BORDER", "LAYOUT_TYPE_SMART_ICON_GROUP_GRID_4XN", "LAYOUT_TYPE_SMART_ICON_GROUP_GRID", "LAYOUT_TYPE_NATIVE_VIDEO_INLINE", "LAYOUT_TYPE_COMBO_CAROUSEL_WITH_FOOTER", "LAYOUT_TYPE_COMBO_CAROUSEL", "LAYOUT_BANNER_CURTAIN", "LAYOUT_BANNER_CURTAIN_HOME_CLASS", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum WidgetLayoutType {
    LAYOUT_H1_BANNER(100003, ViewHolderFactory.TYPE_H1_BANNER),
    LAYOUT_H1_FULL_BANNER(100004, ViewHolderFactory.TYPE_H1_FULL_BANNER),
    LAYOUT_H1_BANNER_FULL_WIDTH_CLASS(100005, ViewHolderFactory.TYPE_H1_BANNER_FULL_WIDTH_CLASS),
    LAYOUT_H1_FULL_BANNER_FULL_WIDTH_CLASS(100006, ViewHolderFactory.TYPE_H1_FULL_BANNER_FULL_WIDTH_CLASS),
    LAYOUT_CAROUSEL_BS1_LOW_DIMENTION_IAMGE(100007, ViewHolderFactory.TYPE_CAROUSEL_BS1_LOW_DIMENTION_IAMGE),
    LAYOUT_H1_FULL_BANNER_HOME_BANNER(100008, ViewHolderFactory.TYPE_H1_FULL_BANNER_HOME_BANNER),
    LAYOUT_H1_BANNER_HOME_BANNER(100009, ViewHolderFactory.TYPE_H1_BANNER_HOME_BANNER),
    LAYOUT_CAROUSEL_BS1(100010, ViewHolderFactory.TYPE_CAROUSEL_BS1),
    LAYOUT_HOME_THIN_BANNER(100011, ViewHolderFactory.TYPE_HOME_THIN_BANNER),
    LAYOUT_THIN_BANNER(100012, "thin-banner"),
    LAYOUT_BANNER_2(100014, ViewHolderFactory.TYPE_BANNER_2),
    LAYOUT_BANNER_3(100015, ViewHolderFactory.TYPE_BANNER_3),
    LAYOUT_BANNER_3XN(100016, ViewHolderFactory.TYPE_BANNER_3XN),
    LAYOUT_BANNER_3XN_HOME(100017, ViewHolderFactory.TYPE_BANNER_3XN_HOME),
    LAYOUT_BANNER_2_FULL_WIDTH_CLASS(100019, ViewHolderFactory.TYPE_BANNER_2_FULL_WIDTH),
    LAYOUT_BANNER_3_FULL_WIDTH_CLASS(100020, ViewHolderFactory.TYPE_BANNER_3_FULL_WIDTH),
    LAYOUT_TYPE_CAROSUEL_ICON_4X(100022, ViewHolderFactory.TYPE_CAROUSEL_ICON_4X),
    LAYOUT_TYPE_CASHBACK_OFFER(100025, ViewHolderFactory.TYPE_CASHBACK_OFFER_WIDGET),
    LAYOUT_TYPE_SMART_ICON_GROUP_GRID_4XN_NO_BORDER(100026, ViewHolderFactory.LAYOUT_SMART_ICON_GROUP_GRID_4XN_NO_BORDER),
    LAYOUT_TYPE_SMART_ICON_GROUP_GRID_NO_BORDER(100027, ViewHolderFactory.LAYOUT_SMART_ICON_GROUP_GRID_NO_BORDER),
    LAYOUT_TYPE_SMART_ICON_GROUP_GRID_4XN(100028, ViewHolderFactory.LAYOUT_SMART_ICON_GROUP_GRID_4XN),
    LAYOUT_TYPE_SMART_ICON_GROUP_GRID(100029, ViewHolderFactory.LAYOUT_SMART_ICON_GROUP_GRID),
    LAYOUT_TYPE_NATIVE_VIDEO_INLINE(100030, ViewHolderFactory.TYPE_NATIVE_VIDEO_INLINE),
    LAYOUT_TYPE_COMBO_CAROUSEL_WITH_FOOTER(100031, ViewHolderFactory.TYPE_COMBO_CAROUSEL_WITH_FOOTER),
    LAYOUT_TYPE_COMBO_CAROUSEL(100032, ViewHolderFactory.TYPE_COMBO_CAROUSEL),
    LAYOUT_BANNER_CURTAIN(100033, "banner-curtain"),
    LAYOUT_BANNER_CURTAIN_HOME_CLASS(100034, ViewHolderFactory.TYPE_BANNER_CURTAIN_HOME_CLASS);

    private final int index;
    private final String layoutName;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<WidgetLayoutType[]> enumValues$delegate = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.utils.HUx1xD
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WidgetLayoutType.values();
        }
    });
    private static final Lazy<Integer> enumSize$delegate = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.utils.HTDmd
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(WidgetLayoutType.enumSize_delegate$lambda$1());
        }
    });
    private static final int STARTING_INDEX = 100003;
    private static final int ENDING_INDEX = 100099;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0014\u001a\u00020\u00152\u000b\u0010\u0016\u001a\u00070\u0017¢\u0006\u0002\b\u00182\u000b\u0010\u0019\u001a\u00070\u001a¢\u0006\u0002\b\u00182\u0006\u0010\u001b\u001a\u00020\u0015J\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\fJ\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\fJ\u000e\u0010 \u001a\u00020\f2\u0006\u0010!\u001a\u00020\u0017J\u0016\u0010 \u001a\u00020\f2\u0006\u0010!\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\fJ\u0018\u0010\"\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\fH\u0002J\u000e\u0010#\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u0017R!\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\fX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\fX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000e¨\u0006$"}, d2 = {"Lnet/one97/storefront/utils/WidgetLayoutType$Companion;", "", "<init>", "()V", "enumValues", "", "Lnet/one97/storefront/utils/WidgetLayoutType;", "getEnumValues", "()[Lnet/one97/storefront/utils/WidgetLayoutType;", "enumValues$delegate", "Lkotlin/Lazy;", "enumSize", "", "getEnumSize", "()I", "enumSize$delegate", "STARTING_INDEX", "getSTARTING_INDEX", "ENDING_INDEX", "getENDING_INDEX", "isValidItem", "", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "Lorg/jetbrains/annotations/NotNull;", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "isCacheResponse", "getLayoutTypeNameNameFromIndex", "", "index", "v2ViewTypeMultiplier", "getLayoutTypeIndexfromName", "pageLayoutV2", "getFlavourMultiplier", "getRecyclerIdentifier", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final int getEnumSize() {
            return ((Number) WidgetLayoutType.enumSize$delegate.getValue()).intValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final WidgetLayoutType[] getEnumValues() {
            return (WidgetLayoutType[]) WidgetLayoutType.enumValues$delegate.getValue();
        }

        private final int getFlavourMultiplier(View pageLayoutV2, int v2ViewTypeMultiplier) {
            if (v2ViewTypeMultiplier == 1 || !"v2".equals(pageLayoutV2.getStorefrontUiType())) {
                return 1;
            }
            return v2ViewTypeMultiplier;
        }

        public final int getENDING_INDEX() {
            return WidgetLayoutType.ENDING_INDEX;
        }

        public final int getLayoutTypeIndexfromName(View pageLayoutV2) {
            Intrinsics.checkNotNullParameter(pageLayoutV2, "pageLayoutV2");
            return getLayoutTypeIndexfromName(pageLayoutV2, 1);
        }

        public final String getLayoutTypeNameNameFromIndex(int index) {
            return getLayoutTypeNameNameFromIndex(index, 1);
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final int getRecyclerIdentifier(View pageLayoutV2) {
            Intrinsics.checkNotNullParameter(pageLayoutV2, "pageLayoutV2");
            WidgetLayoutType[] enumValues = getEnumValues();
            int enumSize = getEnumSize();
            for (int i10 = 0; i10 < enumSize; i10++) {
                WidgetLayoutType widgetLayoutType = enumValues[i10];
                if (StringsKt.equals(widgetLayoutType.getLayoutName(), pageLayoutV2.getType(), true)) {
                    String layoutName = widgetLayoutType.getLayoutName();
                    switch (layoutName.hashCode()) {
                        case -1032895166:
                            if (layoutName.equals(ViewHolderFactory.TYPE_BANNER_2) && Intrinsics.areEqual(pageLayoutV2.getClassName(), ViewHolderFactory.CLASS_FULL_WIDTH_IMAGE)) {
                                return WidgetLayoutType.LAYOUT_BANNER_2_FULL_WIDTH_CLASS.getIndex();
                            }
                            break;
                        case -1032894205:
                            if (layoutName.equals(ViewHolderFactory.TYPE_BANNER_3) && Intrinsics.areEqual(pageLayoutV2.getClassName(), ViewHolderFactory.CLASS_FULL_WIDTH_IMAGE)) {
                                return WidgetLayoutType.LAYOUT_BANNER_3_FULL_WIDTH_CLASS.getIndex();
                            }
                            break;
                        case -1032893368:
                            if (layoutName.equals(ViewHolderFactory.TYPE_BANNER_3XN) && Intrinsics.areEqual(pageLayoutV2.getClassName(), "home")) {
                                return WidgetLayoutType.LAYOUT_BANNER_3XN_HOME.getIndex();
                            }
                            break;
                        case -86181343:
                            if (layoutName.equals(ViewHolderFactory.TYPE_NATIVE_VIDEO_INLINE)) {
                                long j10 = -1;
                                long j11 = 100000;
                                Long id2 = pageLayoutV2.getId() != null ? pageLayoutV2.getId() : 0L;
                                Intrinsics.checkNotNull(id2);
                                return (int) (j10 * (j11 + id2.longValue()));
                            }
                            break;
                        case -76238605:
                            if (layoutName.equals(ViewHolderFactory.LAYOUT_SMART_ICON_GROUP_GRID_4XN)) {
                                MetaLayout metaLayout = pageLayoutV2.getmMetaLayout();
                                return !StringUtils.isEmpty(metaLayout != null ? metaLayout.getmBoundaryColor() : null) ? ViewHolderFactory.parseViewType(pageLayoutV2.getType()) : WidgetLayoutType.LAYOUT_TYPE_SMART_ICON_GROUP_GRID_4XN_NO_BORDER.getIndex();
                            }
                            break;
                        case 97555135:
                            if (layoutName.equals(ViewHolderFactory.TYPE_COMBO_CAROUSEL)) {
                                if (ClickableRVChildViewHolder.isValidTextFooter(pageLayoutV2)) {
                                    return WidgetLayoutType.LAYOUT_TYPE_COMBO_CAROUSEL_WITH_FOOTER.getIndex();
                                }
                                ViewHolderFactory.parseViewType(pageLayoutV2.getType());
                            }
                            break;
                        case 207293681:
                            if (layoutName.equals("banner-curtain") && Intrinsics.areEqual(pageLayoutV2.getClassName(), "home")) {
                                return WidgetLayoutType.LAYOUT_BANNER_CURTAIN_HOME_CLASS.getIndex();
                            }
                            break;
                        case 355717414:
                            if (layoutName.equals(ViewHolderFactory.TYPE_H1_FULL_BANNER)) {
                                String className = pageLayoutV2.getClassName();
                                if (Intrinsics.areEqual(className, ViewHolderFactory.CLASS_FULL_WIDTH_IMAGE)) {
                                    return WidgetLayoutType.LAYOUT_H1_FULL_BANNER_FULL_WIDTH_CLASS.getIndex();
                                }
                                if (Intrinsics.areEqual(className, "home")) {
                                    return WidgetLayoutType.LAYOUT_H1_FULL_BANNER_HOME_BANNER.getIndex();
                                }
                            }
                            break;
                        case 388274352:
                            if (layoutName.equals(ViewHolderFactory.TYPE_H1_BANNER)) {
                                String className2 = pageLayoutV2.getClassName();
                                if (Intrinsics.areEqual(className2, ViewHolderFactory.CLASS_FULL_WIDTH_IMAGE)) {
                                    return WidgetLayoutType.LAYOUT_H1_BANNER_FULL_WIDTH_CLASS.getIndex();
                                }
                                if (Intrinsics.areEqual(className2, "home")) {
                                    return WidgetLayoutType.LAYOUT_H1_BANNER_HOME_BANNER.getIndex();
                                }
                            }
                            break;
                        case 562539744:
                            if (layoutName.equals("thin-banner") && Intrinsics.areEqual(pageLayoutV2.getClassName(), "home")) {
                                return WidgetLayoutType.LAYOUT_HOME_THIN_BANNER.getIndex();
                            }
                            break;
                        case 1434954660:
                            if (layoutName.equals(ViewHolderFactory.LAYOUT_SMART_ICON_GROUP_GRID)) {
                                MetaLayout metaLayout2 = pageLayoutV2.getmMetaLayout();
                                return !StringUtils.isEmpty(metaLayout2 != null ? metaLayout2.getmBoundaryColor() : null) ? ViewHolderFactory.parseViewType(pageLayoutV2.getType()) : WidgetLayoutType.LAYOUT_TYPE_SMART_ICON_GROUP_GRID_NO_BORDER.getIndex();
                            }
                            break;
                    }
                    return widgetLayoutType.getIndex();
                }
            }
            return ViewHolderFactory.parseViewType(pageLayoutV2.getType());
        }

        public final int getSTARTING_INDEX() {
            return WidgetLayoutType.STARTING_INDEX;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:173:0x02ed A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:20:0x0071  */
        /* JADX WARN: Code duplicated, block: B:22:0x0084 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:38:0x00ba  */
        /* JADX WARN: Code duplicated, block: B:40:0x00cd A[RETURN] */
        /* JADX WARN: Code restructure failed: missing block: B:100:0x01d2, code lost:
        
            if (r13.equals("smart-icon-scroll-ticker") == false) goto L174;
         */
        /* JADX WARN: Code restructure failed: missing block: B:106:0x01e2, code lost:
        
            if (r13.equals(net.one97.storefront.utils.ViewHolderFactory.TYPE_CAROUSEL_TICKER) == false) goto L174;
         */
        /* JADX WARN: Code restructure failed: missing block: B:109:0x01ee, code lost:
        
            return net.one97.storefront.common.StringUtils.isEmpty(r22.getItemType());
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x008a, code lost:
        
            if (r13.equals(net.one97.storefront.utils.ViewHolderFactory.TYPE_RECO_RECHARGE) == false) goto L174;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x00d3, code lost:
        
            if (r13.equals(net.one97.storefront.utils.ViewHolderFactory.TYPE_SCROLL_REMINDER) == false) goto L174;
         */
        /* JADX WARN: Code restructure failed: missing block: B:64:0x0129, code lost:
        
            if (r13.equals(net.one97.storefront.utils.ViewHolderFactory.TYPE_CAROUSEL_ICON_4X) == false) goto L174;
         */
        /* JADX WARN: Code restructure failed: missing block: B:66:0x012d, code lost:
        
            r0 = net.one97.storefront.utils.ItemViewHolderFactory.VIEW_TYPE_CHILD_HOLDER_MAP;
            r3 = r22.getItemType();
         */
        /* JADX WARN: Code restructure failed: missing block: B:67:0x0133, code lost:
        
            if (r3 == null) goto L69;
         */
        /* JADX WARN: Code restructure failed: missing block: B:68:0x0135, code lost:
        
            r3 = r3.toLowerCase(java.util.Locale.ROOT);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, "toLowerCase(...)");
         */
        /* JADX WARN: Code restructure failed: missing block: B:69:0x013f, code lost:
        
            r3 = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:71:0x0145, code lost:
        
            if (r0.containsKey(r3) == false) goto L75;
         */
        /* JADX WARN: Code restructure failed: missing block: B:72:0x0147, code lost:
        
            r0 = net.one97.storefront.utils.RecoUtils.INSTANCE;
            r1 = r21.getType();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, "getType(...)");
         */
        /* JADX WARN: Code restructure failed: missing block: B:73:0x0158, code lost:
        
            if (r0.isItemDataTypeAllowed$storefront_release(r1, r22.getDataType()) == false) goto L75;
         */
        /* JADX WARN: Code restructure failed: missing block: B:74:0x015a, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:75:0x015b, code lost:
        
            return false;
         */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean isValidItem(net.one97.storefront.modal.sfcommon.View r21, net.one97.storefront.modal.sfcommon.Item r22, boolean r23) {
            /*
                Method dump skipped, instruction units count: 824
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.storefront.utils.WidgetLayoutType.Companion.isValidItem(net.one97.storefront.modal.sfcommon.View, net.one97.storefront.modal.sfcommon.Item, boolean):boolean");
        }

        private Companion() {
        }

        public final int getLayoutTypeIndexfromName(View pageLayoutV2, int v2ViewTypeMultiplier) {
            Intrinsics.checkNotNullParameter(pageLayoutV2, "pageLayoutV2");
            return getRecyclerIdentifier(pageLayoutV2) * getFlavourMultiplier(pageLayoutV2, v2ViewTypeMultiplier);
        }

        public final String getLayoutTypeNameNameFromIndex(int index, int v2ViewTypeMultiplier) {
            WidgetLayoutType[] enumValues = getEnumValues();
            LogUtils.d("WidgetLayoutType", "getLayoutTypeNameNameFromIndex: " + index);
            if (index % v2ViewTypeMultiplier == 0) {
                index /= v2ViewTypeMultiplier;
            }
            LogUtils.d("WidgetLayoutType", "getLayoutTypeNameNameFromIndex: " + index);
            if (index < 0 && Math.abs(index) > 100000 && index != -2500000 && index != -2501000) {
                return ViewHolderFactory.TYPE_NATIVE_VIDEO_INLINE;
            }
            for (WidgetLayoutType widgetLayoutType : enumValues) {
                if (widgetLayoutType.getIndex() == index) {
                    return widgetLayoutType.getLayoutName();
                }
            }
            String viewType = ViewHolderFactory.getViewType(index);
            return viewType == null ? ViewHolderFactory.TYPE_IGNORE_WIDGET : viewType;
        }
    }

    WidgetLayoutType(int i10, String str) {
        this.index = i10;
        this.layoutName = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int enumSize_delegate$lambda$1() {
        return INSTANCE.getEnumValues().length;
    }

    public static EnumEntries<WidgetLayoutType> getEntries() {
        return $ENTRIES;
    }

    public final int getIndex() {
        return this.index;
    }

    public final String getLayoutName() {
        return this.layoutName;
    }
}
