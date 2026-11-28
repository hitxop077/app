package net.one97.storefront.color.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\u001a\u001a\u00020\u001bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lnet/one97/storefront/color/model/SFBaseColorModel;", "", "colorEnum", "Lnet/one97/storefront/color/SFPalette$SFColorEnum;", "defaultColor", "", "sfDrivenColor", "", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "<init>", "(Lnet/one97/storefront/color/SFPalette$SFColorEnum;ILjava/lang/String;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "getColorEnum", "()Lnet/one97/storefront/color/SFPalette$SFColorEnum;", "getDefaultColor", "()I", "getSfDrivenColor", "()Ljava/lang/String;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "resolvedColor", "", "getResolvedColor", "()Z", "setResolvedColor", "(Z)V", "getColorAttribute", "Lnet/one97/storefront/color/SFPalette$SFColorAttribute;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class SFBaseColorModel {
    public static final int $stable = 8;
    private final SFPalette.SFColorEnum colorEnum;
    private final CustomAction customAction;
    private final int defaultColor;
    private boolean resolvedColor;
    private final String sfDrivenColor;

    public SFBaseColorModel(SFPalette.SFColorEnum colorEnum, int i10, String str, CustomAction customAction) {
        Intrinsics.checkNotNullParameter(colorEnum, "colorEnum");
        this.colorEnum = colorEnum;
        this.defaultColor = i10;
        this.sfDrivenColor = str;
        this.customAction = customAction;
    }

    public final SFPalette.SFColorAttribute getColorAttribute() {
        return getColorEnum().getColorName();
    }

    public SFPalette.SFColorEnum getColorEnum() {
        return this.colorEnum;
    }

    public CustomAction getCustomAction() {
        return this.customAction;
    }

    public int getDefaultColor() {
        return this.defaultColor;
    }

    public final boolean getResolvedColor() {
        return this.resolvedColor;
    }

    public String getSfDrivenColor() {
        return this.sfDrivenColor;
    }

    public final void setResolvedColor(boolean z10) {
        this.resolvedColor = z10;
    }
}
