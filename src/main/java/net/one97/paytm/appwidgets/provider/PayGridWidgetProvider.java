package net.one97.paytm.appwidgets.provider;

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
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.concurrent.internal.IXFl.pdEt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.appwidgets.utils.WidgetUtils;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.listeners.ISFCommunicationListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.GaHandler;
import p229he.GU39Hcg;
import p229he.JQAVH;
import p229he.W7Cnq5;
import p497q7.BgOcqi;
import p497q7.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00142\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0019\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\u001d\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lnet/one97/paytm/appwidgets/provider/PayGridWidgetProvider;", "Landroid/appwidget/AppWidgetProvider;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/appwidget/AppWidgetManager;", "appWidgetManager", "", "appWidgetIds", "", "onUpdate", "(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;[I)V", "", "action", "type", "position", "Landroid/app/PendingIntent;", "aXYSYCVY", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/app/PendingIntent;", "Landroid/widget/RemoteViews;", "zDWsfFRp", "(Landroid/content/Context;)Landroid/widget/RemoteViews;", "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "onEnabled", "(Landroid/content/Context;)V", "onDeleted", "(Landroid/content/Context;[I)V", "home_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PayGridWidgetProvider extends AppWidgetProvider {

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
            widgetUtils.zPJpxWz("Four Services", true, false, context, mY3jR.dUI84(applicationContext, CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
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
            widgetUtils.zPJpxWz("Four Services", false, true, context, mY3jR.dUI84(applicationContext, CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final void eLbhX59K(Intent intent) {
        GaHandler.getInstance().sendClickEventForWidgets(intent.getAction(), "home_widget_4xn", intent.getStringExtra("position"), "home_OSwidget");
    }

    public final PendingIntent aXYSYCVY(Context context, String action, String type, String position) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(position, "position");
        Intent intent = new Intent(context, (Class<?>) PayGridWidgetProvider.class);
        intent.setAction(action);
        intent.putExtra("itemType", type);
        intent.putExtra("position", position);
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 67108864);
        Intrinsics.checkNotNullExpressionValue(broadcast, "getBroadcast(...)");
        return broadcast;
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
        super.onReceive(context, intent);
        if (intent != null) {
            if (!intent.hasExtra("itemType") || !"payGrid".equals(intent.getStringExtra("itemType"))) {
                if (!Intrinsics.areEqual(intent.getAction(), "updateMultiServiceWidget") || context == null) {
                    return;
                }
                AppWidgetManager.getInstance(context).updateAppWidget(new ComponentName(context, (Class<?>) PayGridWidgetProvider.class), zDWsfFRp(context));
                return;
            }
            Item item = new Item();
            WidgetUtils widgetUtils = WidgetUtils.eszJ2B0a;
            String action = intent.getAction();
            if (action == null) {
                action = "";
            }
            item.setmUrl(widgetUtils.aXYSYCVY(action, intent.getStringExtra("itemType")));
            ISFCommunicationListener communicationListener = SFArtifact.getInstance().getCommunicationListener();
            if (communicationListener != null) {
                communicationListener.handleDeeplinkUrl(context != null ? context.getApplicationContext() : null, item);
            }
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: net.one97.paytm.appwidgets.provider.MY3jR
                @Override // java.lang.Runnable
                public final void run() {
                    PayGridWidgetProvider.eLbhX59K(intent);
                }
            }, 500L);
        }
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] appWidgetIds) {
        if (appWidgetIds != null) {
            for (int i10 : appWidgetIds) {
                if (appWidgetManager != null) {
                    appWidgetManager.updateAppWidget(i10, zDWsfFRp(context));
                }
            }
        }
    }

    public final RemoteViews zDWsfFRp(Context context) {
        RemoteViews remoteViews = new RemoteViews(context != null ? context.getPackageName() : null, GU39Hcg.layout_pay_grid_widget);
        if (context != null) {
            remoteViews.setOnClickPendingIntent(W7Cnq5.scan_and_pay, aXYSYCVY(context, pdEt.PJVuGxvTHw, "payGrid", "1"));
            remoteViews.setOnClickPendingIntent(W7Cnq5.send_money, aXYSYCVY(context, "Send Money", "payGrid", "2"));
            remoteViews.setOnClickPendingIntent(W7Cnq5.recharge_bills, aXYSYCVY(context, "Recharge & Pay Bills", "payGrid", "3"));
            remoteViews.setOnClickPendingIntent(W7Cnq5.balance_history, aXYSYCVY(context, "A/C Balance & History", "payGrid", "4"));
            BgOcqi.qLLw0g(context, BgOcqi.eLbhX59K(context));
            remoteViews.setTextViewText(W7Cnq5.text1, context.getResources().getString(JQAVH.scan_amp_pay));
            remoteViews.setTextViewText(W7Cnq5.text2, context.getResources().getString(JQAVH.send_money));
            remoteViews.setTextViewText(W7Cnq5.text3, context.getResources().getString(JQAVH.recharge_amp_pay_bills));
            remoteViews.setTextViewText(W7Cnq5.text4, context.getResources().getString(JQAVH.a_c_balance_amp_history));
        }
        return remoteViews;
    }
}
