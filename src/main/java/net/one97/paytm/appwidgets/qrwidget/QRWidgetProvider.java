package net.one97.paytm.appwidgets.qrwidget;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.widget.RemoteViews;
import com.paytm.network.CJRCommonNetworkCall;
import java.io.Serializable;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.appwidgets.utils.WidgetUtils;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.profilecard.entity.GU39Hcg;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.listeners.ISFCommunicationListener;
import net.one97.storefront.listeners.IVerticalCallbackListener;
import net.one97.storefront.modal.SFVerticalErrorModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.GaHandler;
import p229he.W7Cnq5;
import p229he.XbU7b;
import p497q7.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\u001f\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010!\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b!\u0010\"J#\u0010#\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lnet/one97/paytm/appwidgets/qrwidget/QRWidgetProvider;", "Landroid/appwidget/AppWidgetProvider;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/appwidget/AppWidgetManager;", "appWidgetManager", "", "appWidgetIds", "", "onUpdate", "(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;[I)V", "Lnet/one97/paytm/profilecard/entity/W7Cnq5;", "data", "", "layoutId", "Landroid/widget/RemoteViews;", "zDWsfFRp", "(Landroid/content/Context;Lnet/one97/paytm/profilecard/entity/W7Cnq5;I)Landroid/widget/RemoteViews;", "remoteViews", "ivfTYNl", "(Landroid/content/Context;Landroid/widget/RemoteViews;)V", "", "action", "type", "Landroid/app/PendingIntent;", "aXYSYCVY", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Landroid/app/PendingIntent;", "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "onEnabled", "(Landroid/content/Context;)V", "onDeleted", "(Landroid/content/Context;[I)V", "home_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QRWidgetProvider extends AppWidgetProvider {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Context context, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$context, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            WidgetUtils widgetUtils = WidgetUtils.eszJ2B0a;
            Context context = this.$context;
            C6.AAnYcst.MY3jR mY3jR = C6.AAnYcst.aXYSYCVY;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            widgetUtils.zPJpxWz("Single Service", true, false, context, mY3jR.dUI84(applicationContext, CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH));
            GaHandler.getInstance().sendClickEventForWidgets("QR Services", "home_widget_added", "", "home_OSwidget");
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements IVerticalCallbackListener {
        public final /* synthetic */ QRWidgetProvider aXYSYCVY;
        public final /* synthetic */ Context eLbhX59K;
        public final /* synthetic */ Ref.ObjectRef eszJ2B0a;

        public LNd998w(Ref.ObjectRef objectRef, QRWidgetProvider qRWidgetProvider, Context context) {
            this.eszJ2B0a = objectRef;
            this.aXYSYCVY = qRWidgetProvider;
            this.eLbhX59K = context;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // net.one97.storefront.listeners.IVerticalCallbackListener
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Pair data) {
            Intrinsics.checkNotNullParameter(data, "data");
            Object second = data.getSecond();
            Object first = data.getFirst();
            Objects.toString(second);
            Objects.toString(first);
            if (((CharSequence) data.getSecond()).length() > 0) {
                RemoteViews remoteViews = (RemoteViews) this.eszJ2B0a.element;
                int i10 = W7Cnq5.qrtvname;
                remoteViews.setTextViewText(i10, (CharSequence) data.getSecond());
                if (((Number) data.getFirst()).intValue() == yc.AAnYcst.W7Cnq5.BANK_ACCOUNT_NAME.getValue()) {
                    ((RemoteViews) this.eszJ2B0a.element).setTextViewCompoundDrawables(i10, 0, 0, XbU7b.home_qr_widget_kyc_success, 0);
                } else {
                    ((RemoteViews) this.eszJ2B0a.element).setTextViewCompoundDrawables(i10, 0, 0, 0, 0);
                }
            } else {
                ((RemoteViews) this.eszJ2B0a.element).setTextViewCompoundDrawables(W7Cnq5.qrtvname, 0, 0, 0, 0);
            }
            this.aXYSYCVY.ivfTYNl(this.eLbhX59K, (RemoteViews) this.eszJ2B0a.element);
        }

        @Override // net.one97.storefront.listeners.IVerticalCallbackListener
        public void onError(SFVerticalErrorModel errorModel) {
            Intrinsics.checkNotNullParameter(errorModel, "errorModel");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Context context, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$context, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            WidgetUtils widgetUtils = WidgetUtils.eszJ2B0a;
            Context context = this.$context;
            C6.AAnYcst.MY3jR mY3jR = C6.AAnYcst.aXYSYCVY;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            widgetUtils.zPJpxWz("Single Service", false, true, context, mY3jR.dUI84(applicationContext, CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH));
            GaHandler.getInstance().sendClickEventForWidgets("QR Services", "home_widget_removed", "", "home_OSwidget");
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements p472pd.MY3jR {
        public final /* synthetic */ QRWidgetProvider aXYSYCVY;
        public final /* synthetic */ Context eLbhX59K;
        public final /* synthetic */ Ref.ObjectRef eszJ2B0a;

        public RFQ3AA8(Ref.ObjectRef objectRef, QRWidgetProvider qRWidgetProvider, Context context) {
            this.eszJ2B0a = objectRef;
            this.aXYSYCVY = qRWidgetProvider;
            this.eLbhX59K = context;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p472pd.MY3jR
        public void eszJ2B0a(GU39Hcg userData) {
            Intrinsics.checkNotNullParameter(userData, "userData");
            p472pd.MY3jR.C2182MY3jR.eszJ2B0a(this, userData);
            Objects.toString(userData.zDWsfFRp());
            if (!new net.one97.paytm.profilecard.utils.AAnYcst().osx7Pl0E(userData) || userData.zDWsfFRp() == null) {
                ((RemoteViews) this.eszJ2B0a.element).setViewVisibility(W7Cnq5.balance_history_cta_layout, 4);
                ((RemoteViews) this.eszJ2B0a.element).setViewVisibility(W7Cnq5.qrtvname, 4);
                ((RemoteViews) this.eszJ2B0a.element).setViewVisibility(W7Cnq5.errorview, 0);
                ((RemoteViews) this.eszJ2B0a.element).setImageViewResource(W7Cnq5.qrwidget, XbU7b.qr_os_widget_error);
            } else {
                ((RemoteViews) this.eszJ2B0a.element).setViewVisibility(W7Cnq5.balance_history_cta_layout, 0);
                ((RemoteViews) this.eszJ2B0a.element).setViewVisibility(W7Cnq5.qrtvname, 0);
                ((RemoteViews) this.eszJ2B0a.element).setViewVisibility(W7Cnq5.errorview, 8);
                ((RemoteViews) this.eszJ2B0a.element).setImageViewBitmap(W7Cnq5.qrwidget, userData.zDWsfFRp());
            }
            this.aXYSYCVY.ivfTYNl(this.eLbhX59K, (RemoteViews) this.eszJ2B0a.element);
        }
    }

    public static final void eLbhX59K(Intent intent) {
        if (StringsKt.equals$default(intent.getAction(), "QR_Card_Click", false, 2, null)) {
            GaHandler.getInstance().sendClickEventForWidgets("QR_widget_QRclicks", "home_widget_QR", "0", "home_OSwidget");
        }
        if (StringsKt.equals$default(intent.getAction(), "A/C Balance & History", false, 2, null)) {
            GaHandler.getInstance().sendClickEventForWidgets("QR_widget_CTAclicks", "home_widget_QR", "1", "home_OSwidget");
        } else if (StringsKt.equals$default(intent.getAction(), "Refresh", false, 2, null)) {
            GaHandler.getInstance().sendClickEventForWidgets("QR_widget_CTAclicks", "home_widget_QR", "2", "home_OSwidget");
        }
    }

    public final PendingIntent aXYSYCVY(Context context, String action, String type) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(type, "type");
        Intent intent = new Intent(context, (Class<?>) QRWidgetProvider.class);
        intent.setAction(action);
        intent.putExtra("itemType", type);
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 67108864);
        Intrinsics.checkNotNullExpressionValue(broadcast, "getBroadcast(...)");
        return broadcast;
    }

    public final void ivfTYNl(Context context, RemoteViews remoteViews) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(remoteViews, "remoteViews");
        AppWidgetManager.getInstance(context).updateAppWidget(new ComponentName(context, (Class<?>) QRWidgetProvider.class), remoteViews);
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onDeleted(Context context, int[] appWidgetIds) {
        super.onDeleted(context, appWidgetIds);
        if (context != null) {
            Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.eszJ2B0a()), null, null, new MY3jR(context, null), 3, null);
        }
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onEnabled(Context context) {
        super.onEnabled(context);
        if (context != null) {
            Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.eszJ2B0a()), null, null, new AAnYcst(context, null), 3, null);
        }
    }

    @Override // android.appwidget.AppWidgetProvider, android.content.BroadcastReceiver
    public void onReceive(Context context, final Intent intent) {
        String strELbhX59K;
        super.onReceive(context, intent);
        if (intent != null) {
            if (intent.hasExtra("itemType") && "qrWidget".equals(intent.getStringExtra("itemType"))) {
                Item item = new Item();
                if (!StringsKt.equals$default(intent.getAction(), "A/C Balance & History", false, 2, null)) {
                    WidgetUtils widgetUtils = WidgetUtils.eszJ2B0a;
                    String action = intent.getAction();
                    if (action == null) {
                        action = "";
                    }
                    item.setmUrl(widgetUtils.eLbhX59K(context, action, ""));
                } else if (context != null) {
                    WidgetUtils widgetUtils2 = WidgetUtils.eszJ2B0a;
                    String strZDWsfFRp = widgetUtils2.zDWsfFRp(context, "ctaurl");
                    if (strZDWsfFRp != null) {
                        String action2 = intent.getAction();
                        strELbhX59K = widgetUtils2.eLbhX59K(context, action2 != null ? action2 : "", strZDWsfFRp);
                    } else {
                        strELbhX59K = null;
                    }
                    item.setmUrl(strELbhX59K);
                }
                ISFCommunicationListener communicationListener = SFArtifact.getInstance().getCommunicationListener();
                if (communicationListener != null) {
                    communicationListener.handleDeeplinkUrl(context != null ? context.getApplicationContext() : null, item);
                }
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: net.one97.paytm.appwidgets.qrwidget.MY3jR
                    @Override // java.lang.Runnable
                    public final void run() {
                        QRWidgetProvider.eLbhX59K(intent);
                    }
                }, 500L);
            } else if (Intrinsics.areEqual(intent.getAction(), "qrWidget")) {
                Serializable serializableExtra = intent.getSerializableExtra("qr_data");
                Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type net.one97.paytm.profilecard.entity.QROsData");
                net.one97.paytm.profilecard.entity.W7Cnq5 w7Cnq5 = (net.one97.paytm.profilecard.entity.W7Cnq5) serializableExtra;
                if (context != null) {
                    zDWsfFRp(context, w7Cnq5, 0);
                }
            }
            WidgetUtils.eszJ2B0a.osx7Pl0E(intent.getAction(), context, QRWidgetProvider.class);
        }
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] appWidgetIds) {
        if (appWidgetIds != null) {
            for (int i10 : appWidgetIds) {
                if (appWidgetManager != null) {
                    appWidgetManager.updateAppWidget(i10, context != null ? zDWsfFRp(context, null, 0) : null);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, android.widget.RemoteViews] */
    public final RemoteViews zDWsfFRp(Context context, net.one97.paytm.profilecard.entity.W7Cnq5 data, int layoutId) {
        Context context2;
        String ctaUrl;
        Intrinsics.checkNotNullParameter(context, "context");
        if (data != null) {
            data.isResetWidget();
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new RemoteViews(context.getPackageName(), p229he.GU39Hcg.layout_qr_widget);
        if (data != null && data.isResetWidget()) {
            ((RemoteViews) objectRef.element).setViewVisibility(W7Cnq5.qrtvname, 4);
            ((RemoteViews) objectRef.element).setViewVisibility(W7Cnq5.balance_history_cta_layout, 4);
            ((RemoteViews) objectRef.element).setImageViewBitmap(W7Cnq5.qrwidget, null);
            ((RemoteViews) objectRef.element).setViewVisibility(W7Cnq5.errorview, 0);
            ((RemoteViews) objectRef.element).setOnClickPendingIntent(W7Cnq5.tvrefresh, aXYSYCVY(context, "Refresh", "oswidgetRefresh"));
            ivfTYNl(context, (RemoteViews) objectRef.element);
            return (RemoteViews) objectRef.element;
        }
        String ctaText = data != null ? data.getCtaText() : null;
        if (ctaText != null && ctaText.length() != 0) {
            if (data != null) {
                data.getCtaText();
            }
            RemoteViews remoteViews = (RemoteViews) objectRef.element;
            int i10 = W7Cnq5.balance_history_cta_layout;
            remoteViews.setTextViewText(i10, data != null ? data.getCtaText() : null);
            if ((data != null ? data.getQrBitmap() : null) != null) {
                ((RemoteViews) objectRef.element).setViewVisibility(i10, 0);
            } else {
                ((RemoteViews) objectRef.element).setViewVisibility(i10, 4);
            }
            ivfTYNl(context, (RemoteViews) objectRef.element);
        }
        if (data == null || data.getQrBitmap() == null || !data.isValidQR() || data.getName() == null) {
            p497q7.LNd998w.iQPti(context.getApplicationContext());
            if (p497q7.LNd998w.iQPti(context.getApplicationContext())) {
                context2 = context;
                p740yc.RFQ3AA8.eLbhX59K().qLLw0g(context2, new RFQ3AA8(objectRef, this, context), net.one97.paytm.profilecard.entity.XbU7b.MT_PROFILE_CARD, "", true);
                p740yc.RFQ3AA8.aXYSYCVY().eImdmIyv(new LNd998w(objectRef, this, context2));
            } else {
                context2 = context;
                ((RemoteViews) objectRef.element).setViewVisibility(W7Cnq5.qrtvname, 4);
                ((RemoteViews) objectRef.element).setViewVisibility(W7Cnq5.balance_history_cta_layout, 4);
                ((RemoteViews) objectRef.element).setViewVisibility(W7Cnq5.errorview, 0);
                ((RemoteViews) objectRef.element).setImageViewResource(W7Cnq5.qrwidget, XbU7b.qr_os_widget_error);
                ivfTYNl(context2, (RemoteViews) objectRef.element);
            }
        } else {
            if (data.getQrBitmap() != null) {
                ((RemoteViews) objectRef.element).setViewVisibility(W7Cnq5.qrtvname, 0);
                ((RemoteViews) objectRef.element).setViewVisibility(W7Cnq5.balance_history_cta_layout, 0);
                ((RemoteViews) objectRef.element).setViewVisibility(W7Cnq5.errorview, 8);
                RemoteViews remoteViews2 = (RemoteViews) objectRef.element;
                int i11 = W7Cnq5.qrwidget;
                net.one97.paytm.homepage.utils.Lx1jI.MY3jR mY3jR = net.one97.paytm.homepage.utils.Lx1jI.ivfTYNl;
                byte[] qrBitmap = data.getQrBitmap();
                Intrinsics.checkNotNullExpressionValue(qrBitmap, "getQrBitmap(...)");
                remoteViews2.setImageViewBitmap(i11, mY3jR.zDWsfFRp(qrBitmap));
            } else {
                ((RemoteViews) objectRef.element).setViewVisibility(W7Cnq5.qrtvname, 4);
                ((RemoteViews) objectRef.element).setViewVisibility(W7Cnq5.balance_history_cta_layout, 4);
                ((RemoteViews) objectRef.element).setViewVisibility(W7Cnq5.errorview, 0);
                ((RemoteViews) objectRef.element).setImageViewResource(W7Cnq5.qrwidget, XbU7b.qr_os_widget_error);
            }
            String name = data.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            if (name.length() <= 0 || data.getNameType() != yc.AAnYcst.W7Cnq5.BANK_ACCOUNT_NAME.getValue()) {
                ((RemoteViews) objectRef.element).setTextViewCompoundDrawables(W7Cnq5.qrtvname, 0, 0, 0, 0);
            } else {
                RemoteViews remoteViews3 = (RemoteViews) objectRef.element;
                int i12 = W7Cnq5.qrtvname;
                remoteViews3.setTextViewText(i12, data.getName());
                ((RemoteViews) objectRef.element).setTextViewCompoundDrawables(i12, 0, 0, XbU7b.home_qr_widget_kyc_success, 0);
            }
            ivfTYNl(context, (RemoteViews) objectRef.element);
            context2 = context;
        }
        if (data != null && (ctaUrl = data.getCtaUrl()) != null && ctaUrl.length() != 0) {
            WidgetUtils widgetUtils = WidgetUtils.eszJ2B0a;
            String ctaUrl2 = data.getCtaUrl();
            Intrinsics.checkNotNullExpressionValue(ctaUrl2, "getCtaUrl(...)");
            widgetUtils.rjljd6i(context2, "ctaurl", ctaUrl2);
            widgetUtils.zDWsfFRp(context2, "ctaurl");
        }
        ((RemoteViews) objectRef.element).setOnClickPendingIntent(W7Cnq5.fmlayout, aXYSYCVY(context2, "QR_Card_Click", "qrWidget"));
        ((RemoteViews) objectRef.element).setOnClickPendingIntent(W7Cnq5.tvrefresh, aXYSYCVY(context2, "Refresh", "qrWidget"));
        ((RemoteViews) objectRef.element).setOnClickPendingIntent(W7Cnq5.balance_history_cta_layout, aXYSYCVY(context2, "A/C Balance & History", "qrWidget"));
        ivfTYNl(context2, (RemoteViews) objectRef.element);
        return (RemoteViews) objectRef.element;
    }
}
