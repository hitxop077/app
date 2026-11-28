package net.one97.paytm.nativesdk.instruments.savedCard.view;

import android.content.Context;
import android.text.method.LinkMovementMethod;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.databinding.CvvLessKnowMoreLayoutBinding;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/savedCard/view/CvvLessKnowMoreView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attr", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "viewBinding", "Lnet/one97/paytm/nativesdk/databinding/CvvLessKnowMoreLayoutBinding;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CvvLessKnowMoreView extends FrameLayout {
    public static final int $stable = 8;
    private final CvvLessKnowMoreLayoutBinding viewBinding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CvvLessKnowMoreView(Context context, AttributeSet attr) {
        this(context, attr, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attr, "attr");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(Context context, CvvLessKnowMoreView cvvLessKnowMoreView, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        CvvLessPaymentInfoSheet companion = CvvLessPaymentInfoSheet.INSTANCE.getInstance();
        Intrinsics.checkNotNull(companion);
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        FragmentManager supportFragmentManager = ((AppCompatActivity) context).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        companion.show(supportFragmentManager, CvvLessPaymentInfoSheet.class.getSimpleName());
        cvvLessKnowMoreView.viewBinding.tvDoNotRequireCvv.setText(context.getString(R.string.pg_transaction_dont_require_cvv_text_updated));
        cvvLessKnowMoreView.viewBinding.tvDoNotRequireCvv.setMovementMethod(LinkMovementMethod.getInstance());
        cvvLessKnowMoreView.viewBinding.tvDoNotRequireCvv.setVisibility(0);
        return Unit.INSTANCE;
    }

    public /* synthetic */ CvvLessKnowMoreView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CvvLessKnowMoreView(final Context context, AttributeSet attr, int i10) {
        super(context, attr, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attr, "attr");
        CvvLessKnowMoreLayoutBinding cvvLessKnowMoreLayoutBindingInflate = CvvLessKnowMoreLayoutBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(cvvLessKnowMoreLayoutBindingInflate, "inflate(...)");
        this.viewBinding = cvvLessKnowMoreLayoutBindingInflate;
        TextView cvvLessKnowMore = cvvLessKnowMoreLayoutBindingInflate.cvvLessKnowMore;
        Intrinsics.checkNotNullExpressionValue(cvvLessKnowMore, "cvvLessKnowMore");
        ExtensionsKt.setSafeOnClickListener(cvvLessKnowMore, new Function1() { // from class: net.one97.paytm.nativesdk.instruments.savedCard.view.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CvvLessKnowMoreView._init_$lambda$0(context, this, (View) obj);
            }
        });
    }
}
