package net.one97.paytm.appwidgets.singleservice;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.SizeF;
import android.widget.RemoteViews;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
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
import p229he.W7Cnq5;
import p497q7.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 -2\u00020\u0001:\u0001.B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ5\u0010\u0011\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0017¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00192\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001e\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010 \u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b \u0010!J#\u0010\"\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\"\u0010#J-\u0010(\u001a\u0016\u0012\u0004\u0012\u00020&\u0018\u00010%j\n\u0012\u0004\u0012\u00020&\u0018\u0001`'2\b\u0010$\u001a\u0004\u0018\u00010\u000fH\u0003¢\u0006\u0004\b(\u0010)J3\u0010+\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010*\u001a\u00020\u0013H\u0003¢\u0006\u0004\b+\u0010,¨\u0006/"}, d2 = {"Lnet/one97/paytm/appwidgets/singleservice/SingleServiceWidgetProviderTwo;", "Landroid/appwidget/AppWidgetProvider;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/appwidget/AppWidgetManager;", "appWidgetManager", "", "appWidgetIds", "", "onUpdate", "(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;[I)V", "", "appWidgetId", "Landroid/os/Bundle;", "newOptions", "onAppWidgetOptionsChanged", "(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;ILandroid/os/Bundle;)V", "", "action", "type", "Landroid/app/PendingIntent;", "aXYSYCVY", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Landroid/app/PendingIntent;", "Landroid/widget/RemoteViews;", "ivfTYNl", "(Landroid/content/Context;)Landroid/widget/RemoteViews;", "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "onEnabled", "(Landroid/content/Context;)V", "onDeleted", "(Landroid/content/Context;[I)V", "options", "Ljava/util/ArrayList;", "Landroid/util/SizeF;", "Lkotlin/collections/ArrayList;", "eLbhX59K", "(Landroid/os/Bundle;)Ljava/util/ArrayList;", "caller", "osx7Pl0E", "(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;ILjava/lang/String;)V", "eszJ2B0a", "MY3jR", "home_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SingleServiceWidgetProviderTwo extends AppWidgetProvider {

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
            widgetUtils.zPJpxWz("Single Service 2", false, true, context, mY3jR.dUI84(applicationContext, CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH));
            GaHandler.getInstance().sendClickEventForWidgets("Scan & Pay", "home_widget_2_removed", "", "home_OSwidget");
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Context context, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$context, continuation);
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
            widgetUtils.zPJpxWz("Single Service 2", true, false, context, mY3jR.dUI84(applicationContext, CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH));
            GaHandler.getInstance().sendClickEventForWidgets("Scan & Pay", "home_widget_2_added", "", "home_OSwidget");
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final void zDWsfFRp(Intent intent) {
        GaHandler.getInstance().sendClickEventForWidgets(intent.getAction(), "home_widget_2", "", "home_OSwidget");
    }

    public final PendingIntent aXYSYCVY(Context context, String action, String type) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(type, "type");
        Intent intent = new Intent(context, (Class<?>) SingleServiceWidgetProviderTwo.class);
        intent.setAction(action);
        intent.putExtra("itemType", type);
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 67108864);
        Intrinsics.checkNotNullExpressionValue(broadcast, "getBroadcast(...)");
        return broadcast;
    }

    public final ArrayList eLbhX59K(Bundle options) {
        if (Build.VERSION.SDK_INT >= 33) {
            if (options != null) {
                return options.getParcelableArrayList("appWidgetSizes", SizeF.class);
            }
            return null;
        }
        if (options != null) {
            return options.getParcelableArrayList("appWidgetSizes");
        }
        return null;
    }

    public final RemoteViews ivfTYNl(Context context) {
        RemoteViews remoteViews = new RemoteViews(context != null ? context.getPackageName() : null, GU39Hcg.layout_single_service_widget_two);
        if (context != null) {
            remoteViews.setOnClickPendingIntent(W7Cnq5.scan_and_pay_single_two, aXYSYCVY(context, "Scan & Pay Large", "scanQR"));
        }
        return remoteViews;
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onAppWidgetOptionsChanged(Context context, AppWidgetManager appWidgetManager, int appWidgetId, Bundle newOptions) {
        if (context == null || appWidgetManager == null || newOptions == null) {
            return;
        }
        try {
            osx7Pl0E(context, appWidgetManager, appWidgetId, "onAppWidgetOptionsChanged()");
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onDeleted(Context context, int[] appWidgetIds) {
        super.onDeleted(context, appWidgetIds);
        if (context != null) {
            Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.eszJ2B0a()), null, null, new AAnYcst(context, null), 3, null);
        }
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onEnabled(Context context) {
        super.onEnabled(context);
        if (context != null) {
            Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.eszJ2B0a()), null, null, new RFQ3AA8(context, null), 3, null);
        }
    }

    @Override // android.appwidget.AppWidgetProvider, android.content.BroadcastReceiver
    public void onReceive(Context context, final Intent intent) {
        super.onReceive(context, intent);
        if (intent != null) {
            if (intent.hasExtra("itemType") && "scanQR".equals(intent.getStringExtra("itemType"))) {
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
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: net.one97.paytm.appwidgets.singleservice.N1vNRFSd
                    @Override // java.lang.Runnable
                    public final void run() {
                        SingleServiceWidgetProviderTwo.zDWsfFRp(intent);
                    }
                }, 500L);
            } else if (Intrinsics.areEqual(intent.getAction(), "updateSingleServiceWidgetTwo")) {
                if (context == null) {
                    return;
                } else {
                    AppWidgetManager.getInstance(context).updateAppWidget(new ComponentName(context, (Class<?>) SingleServiceWidgetProviderTwo.class), ivfTYNl(context));
                }
            }
            WidgetUtils.eszJ2B0a.osx7Pl0E(intent.getAction(), context, SingleServiceWidgetProviderTwo.class);
        }
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] appWidgetIds) {
        if (appWidgetIds != null) {
            for (int i10 : appWidgetIds) {
                if (Build.VERSION.SDK_INT >= 31) {
                    try {
                        osx7Pl0E(context, appWidgetManager, i10, "onUpdate()");
                    } catch (Exception e10) {
                        e10.getMessage();
                    }
                } else if (appWidgetManager != null) {
                    appWidgetManager.updateAppWidget(i10, ivfTYNl(context));
                }
            }
        }
    }

    public final void osx7Pl0E(Context context, AppWidgetManager appWidgetManager, int appWidgetId, String caller) {
        ArrayList arrayListELbhX59K = eLbhX59K(appWidgetManager != null ? appWidgetManager.getAppWidgetOptions(appWidgetId) : null);
        SizeF sizeF = arrayListELbhX59K != null ? (SizeF) CollectionsKt.firstOrNull((List) arrayListELbhX59K) : null;
        if (sizeF != null) {
            float fCoerceAtMost = (int) (RangesKt.coerceAtMost(sizeF.getWidth(), sizeF.getHeight()) * 0.9f);
            RemoteViews remoteViewsIvfTYNl = ivfTYNl(context);
            int i10 = W7Cnq5.scan_and_pay_icon_two;
            remoteViewsIvfTYNl.setViewLayoutWidth(i10, fCoerceAtMost, 1);
            remoteViewsIvfTYNl.setViewLayoutHeight(i10, fCoerceAtMost, 1);
            if (appWidgetManager != null) {
                appWidgetManager.updateAppWidget(appWidgetId, remoteViewsIvfTYNl);
            }
        }
    }
}
