package Nd;

import androidx.fragment.app.Fragment;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class N1vNRFSd implements Serializable {
    public static final int $stable = 8;
    private String altImageUrl;
    public Fragment fragment;
    private String headerColor;
    private String imageUrl;
    private boolean isDarkMode;
    private Item item;
    private boolean loginRequired;
    private String name;
    private final int pos;
    private boolean showBottomNav;
    private String tag;
    private String url;
    private String urlType;

    public N1vNRFSd(int i10, boolean z10) {
        String strOZ7qYn;
        this.pos = i10;
        this.isDarkMode = z10;
        this.name = "";
        this.url = "";
        this.urlType = "";
        this.imageUrl = "";
        this.altImageUrl = "";
        this.tag = "";
        this.headerColor = "";
        if (i10 == -1) {
            p740yc.MY3jR mY3jRAXYSYCVY = p740yc.RFQ3AA8.aXYSYCVY();
            this.url = (mY3jRAXYSYCVY == null || (strOZ7qYn = mY3jRAXYSYCVY.oZ7qYn(SFArtifact.getInstance().getContext(), SFConstants.KEY_NEW_HOME_URL)) == null) ? "https://storefront.paytm.com/v2/h/paytm-homepage" : strOZ7qYn;
        }
    }

    public final String getAltImageUrl() {
        return this.altImageUrl;
    }

    public final Fragment getFragment() {
        Fragment fragment = this.fragment;
        if (fragment != null) {
            return fragment;
        }
        Intrinsics.throwUninitializedPropertyAccessException("fragment");
        return null;
    }

    public final String getHeaderColor() {
        return this.headerColor;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final Item getItem() {
        return this.item;
    }

    public final boolean getLoginRequired() {
        return this.loginRequired;
    }

    public final String getName() {
        return this.name;
    }

    public final int getPos() {
        return this.pos;
    }

    public final boolean getShowBottomNav() {
        return this.showBottomNav;
    }

    public final String getTag() {
        return this.tag;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getUrlType() {
        return this.urlType;
    }

    public final boolean isDarkMode() {
        return this.isDarkMode;
    }

    public final void setAltImageUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.altImageUrl = str;
    }

    public final void setDarkMode(boolean z10) {
        this.isDarkMode = z10;
    }

    public final void setFragment(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<set-?>");
        this.fragment = fragment;
    }

    public final void setHeaderColor(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.headerColor = str;
    }

    public final void setImageUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.imageUrl = str;
    }

    public final void setItem(Item item) {
        this.item = item;
    }

    public final void setLoginRequired(boolean z10) {
        this.loginRequired = z10;
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void setShowBottomNav(boolean z10) {
        this.showBottomNav = z10;
    }

    public final void setTag(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tag = str;
    }

    public final void setUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.url = str;
    }

    public final void setUrlType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.urlType = str;
    }

    public /* synthetic */ N1vNRFSd(int i10, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, (i11 & 2) != 0 ? false : z10);
    }
}
