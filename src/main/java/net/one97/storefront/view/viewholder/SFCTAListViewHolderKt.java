package net.one97.storefront.view.viewholder;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u001a\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001H\u0000\u001a8\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0000¨\u0006\u000f"}, d2 = {"resolveListSmallTiUiType", "", "uiType", "listSmallTiSubtitleVisible", "", "subtitle", "listSmallTiHeaderSpacing", "Lnet/one97/storefront/view/viewholder/ListSmallTiHeaderSpacing;", "hasTitle", "hasSubtitle", "titledTitleTopPx", "", "titledHeaderStubTopPx", "titledSpacerTopPx", "titledSpacerHeightPx", "storefront_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SFCTAListViewHolderKt {
    public static final ListSmallTiHeaderSpacing listSmallTiHeaderSpacing(boolean z10, boolean z11, int i10, int i11, int i12, int i13) {
        if (z10) {
            return new ListSmallTiHeaderSpacing(i10, i11, i12, i13);
        }
        if (!z11) {
            i12 = 0;
        }
        if (!z11) {
            i13 = 0;
        }
        return new ListSmallTiHeaderSpacing(0, 0, i12, i13);
    }

    public static final boolean listSmallTiSubtitleVisible(String str) {
        return !(str == null || str.length() == 0);
    }

    public static final String resolveListSmallTiUiType(String uiType) {
        Intrinsics.checkNotNullParameter(uiType, "uiType");
        return "v1";
    }
}
