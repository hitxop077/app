package Zo;

import android.graphics.drawable.Drawable;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class AAnYcst implements Serializable {
    private String description;
    private Drawable icon;
    private boolean isActive;
    private boolean showPaymentRequestCTA;
    private String title;

    public AAnYcst(Drawable drawable, String title, String description, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        this.icon = drawable;
        this.title = title;
        this.description = description;
        this.isActive = z10;
        this.showPaymentRequestCTA = z11;
    }

    public static /* synthetic */ AAnYcst copy$default(AAnYcst aAnYcst, Drawable drawable, String str, String str2, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            drawable = aAnYcst.icon;
        }
        if ((i10 & 2) != 0) {
            str = aAnYcst.title;
        }
        if ((i10 & 4) != 0) {
            str2 = aAnYcst.description;
        }
        if ((i10 & 8) != 0) {
            z10 = aAnYcst.isActive;
        }
        if ((i10 & 16) != 0) {
            z11 = aAnYcst.showPaymentRequestCTA;
        }
        boolean z12 = z11;
        String str3 = str2;
        return aAnYcst.copy(drawable, str, str3, z10, z12);
    }

    public final Drawable component1() {
        return this.icon;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.description;
    }

    public final boolean component4() {
        return this.isActive;
    }

    public final boolean component5() {
        return this.showPaymentRequestCTA;
    }

    public final AAnYcst copy(Drawable drawable, String title, String description, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        return new AAnYcst(drawable, title, description, z10, z11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return Intrinsics.areEqual(this.icon, aAnYcst.icon) && Intrinsics.areEqual(this.title, aAnYcst.title) && Intrinsics.areEqual(this.description, aAnYcst.description) && this.isActive == aAnYcst.isActive && this.showPaymentRequestCTA == aAnYcst.showPaymentRequestCTA;
    }

    public final String getDescription() {
        return this.description;
    }

    public final Drawable getIcon() {
        return this.icon;
    }

    public final boolean getShowPaymentRequestCTA() {
        return this.showPaymentRequestCTA;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        Drawable drawable = this.icon;
        return ((((((((drawable == null ? 0 : drawable.hashCode()) * 31) + this.title.hashCode()) * 31) + this.description.hashCode()) * 31) + Boolean.hashCode(this.isActive)) * 31) + Boolean.hashCode(this.showPaymentRequestCTA);
    }

    public final boolean isActive() {
        return this.isActive;
    }

    public final void setActive(boolean z10) {
        this.isActive = z10;
    }

    public final void setDescription(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.description = str;
    }

    public final void setIcon(Drawable drawable) {
        this.icon = drawable;
    }

    public final void setShowPaymentRequestCTA(boolean z10) {
        this.showPaymentRequestCTA = z10;
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    public String toString() {
        return "MandateStatusItemViewUiModel(icon=" + this.icon + ", title=" + this.title + ", description=" + this.description + ", isActive=" + this.isActive + ", showPaymentRequestCTA=" + this.showPaymentRequestCTA + ")";
    }

    public /* synthetic */ AAnYcst(Drawable drawable, String str, String str2, boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(drawable, str, str2, (i10 & 8) != 0 ? false : z10, (i10 & 16) != 0 ? false : z11);
    }
}
