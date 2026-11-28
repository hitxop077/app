package net.one97.paytm.flyout.customui;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.provider.ThreatDetectionStatus;
import net.one97.storefront.utils.LogUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0017\u0018\u0000 \u00162\u00020\u0001:\u0001\u0017B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ!\u0010\u0011\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lnet/one97/paytm/flyout/customui/HomeSmartImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/graphics/Bitmap;", ThreatDetectionStatus.TYPE_BLOCK_MODE, "", "bitmapHash", "", "setImageBitmap", "(Landroid/graphics/Bitmap;Ljava/lang/String;)V", "njNibPNp", "Ljava/lang/String;", "currentBitmapHash", "vo5p9AUA", "MY3jR", "home_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class HomeSmartImageView extends AppCompatImageView {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public String currentBitmapHash;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int gmzPK = 8;

    /* JADX INFO: renamed from: net.one97.paytm.flyout.customui.HomeSmartImageView$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a(String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            LogUtils.d("HomeSmartImageView", msg);
        }

        public Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeSmartImageView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setImageBitmap(Bitmap bm2, String bitmapHash) {
        if (StringsKt.equals$default(bitmapHash, this.currentBitmapHash, false, 2, null)) {
            INSTANCE.eszJ2B0a("Bitmap matched so skipping load " + this);
            return;
        }
        INSTANCE.eszJ2B0a("Bitmap did not match so loading in " + this);
        setImageBitmap(bm2);
        this.currentBitmapHash = bitmapHash;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeSmartImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeSmartImageView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
