package com.paytm.android.chat.activity;

import android.app.Activity;
import android.app.DownloadManager;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.IBinder;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.snackbar.Snackbar;
import com.paytm.android.chat.base.APCBaseActivity;
import com.paytm.android.chat.data.models.messages.ChatMessageDataModel;
import com.paytm.android.chat.services.MediaPlayerService;
import com.paytm.android.chat.viewmodels.VPCFullScreenVM;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 }2\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00012\u00020\u0005:\u0001~B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\u0007J\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0013\u0010\rJ\u000f\u0010\u0014\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0007J\u0017\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001a\u0010\u0007J\u000f\u0010\u001b\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001b\u0010\u0007J\u0017\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001f\u0010\u0011J\u000f\u0010 \u001a\u00020\bH\u0016¢\u0006\u0004\b \u0010\u0007J\u0017\u0010#\u001a\u00020\b2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\bH\u0014¢\u0006\u0004\b%\u0010\u0007J\u000f\u0010&\u001a\u00020\bH\u0014¢\u0006\u0004\b&\u0010\u0007J\u0017\u0010'\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b'\u0010\u0018J\u000f\u0010(\u001a\u00020\bH\u0014¢\u0006\u0004\b(\u0010\u0007J\u0017\u0010)\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b)\u0010\u0018R\u001b\u0010.\u001a\u00020\u00038TX\u0094\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001b\u00102\u001a\u00020\u00028TX\u0094\u0084\u0002¢\u0006\f\n\u0004\b/\u0010+\u001a\u0004\b0\u00101R\"\u00109\u001a\u0002038\u0010@\u0010X\u0091.¢\u0006\u0012\n\u0004\b\u001a\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010A\u001a\u00020:8\u0010@\u0010X\u0091.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010I\u001a\u00020B8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u001b\u0010\u000f\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010+\u001a\u0004\bK\u0010LR\u001b\u0010Q\u001a\u00020M8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bN\u0010+\u001a\u0004\bO\u0010PR\"\u0010Y\u001a\u00020R8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR*\u0010^\u001a\u0016\u0012\u0004\u0012\u00020\u0015\u0018\u00010Zj\n\u0012\u0004\u0012\u00020\u0015\u0018\u0001`[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0018\u0010b\u001a\u0004\u0018\u00010_8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010e\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0016\u0010i\u001a\u00020f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0016\u0010k\u001a\u00020f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010hR\u0016\u0010n\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u0016\u0010p\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010mR$\u0010x\u001a\u0004\u0018\u00010q8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\br\u0010s\u001a\u0004\bt\u0010u\"\u0004\bv\u0010wR\u0016\u0010|\u001a\u00020y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{¨\u0006\u007f"}, d2 = {"Lcom/paytm/android/chat/activity/APCFullScreenSharedFilesActivity;", "Lcom/paytm/android/chat/base/APCBaseActivity;", "LM2/AAnYcst;", "Lcom/paytm/android/chat/viewmodels/VPCFullScreenVM;", "LY2/H8UuVVi;", "Lf2/H8UuVVi;", "<init>", "()V", "", "d2pAT", "", "message", "nQhc4EwB", "(Ljava/lang/String;)V", "audioUrl", "messageId", "uvpAZ", "(Ljava/lang/String;Ljava/lang/String;)V", "url", "jMJwZ", "gYrer6", "Lcom/paytm/android/chat/data/models/messages/ChatMessageDataModel;", "chatMessageDataModel", "e6J7pX", "(Lcom/paytm/android/chat/data/models/messages/ChatMessageDataModel;)V", "xcLzV", "sRtu3PUY", "dUMDR3", "state", "dJso1", "(LY2/H8UuVVi;)V", "wzitIAJ8", "owktvLvb", "", "current", "m7KrVcu", "(I)V", "onPause", "onDestroy", "r5PETn", "onResume", "jQ1un5PA", "xnFvJEz", "Lkotlin/Lazy;", "jLPNJQ", "()Lcom/paytm/android/chat/viewmodels/VPCFullScreenVM;", "viewModel", "cOkM2", "vuQglJb", "()LM2/AAnYcst;", "binding", "Lcom/paytm/android/chat/managers/syncing/MY3jR;", "Lcom/paytm/android/chat/managers/syncing/MY3jR;", "gmzPK", "()Lcom/paytm/android/chat/managers/syncing/MY3jR;", "setSyncManager$imsdk_release", "(Lcom/paytm/android/chat/managers/syncing/MY3jR;)V", "syncManager", "Lcom/paytm/android/chat/contact/GU39Hcg;", "ytgMq", "Lcom/paytm/android/chat/contact/GU39Hcg;", "vo5p9AUA", "()Lcom/paytm/android/chat/contact/GU39Hcg;", "setContactsManager$imsdk_release", "(Lcom/paytm/android/chat/contact/GU39Hcg;)V", "contactsManager", "Lcom/paytm/android/chat/GU39Hcg;", "lw3QOa", "Lcom/paytm/android/chat/GU39Hcg;", "getGenericChatInteractionHelper", "()Lcom/paytm/android/chat/GU39Hcg;", "setGenericChatInteractionHelper", "(Lcom/paytm/android/chat/GU39Hcg;)V", "genericChatInteractionHelper", "qLTwSRg", "b1ifR025", "()Ljava/lang/String;", "Lf2/SFMiYa;", "kEFka3", "wF4dOnYr", "()Lf2/SFMiYa;", "fullScreenAdapter", "Lcom/paytm/android/chat/utils/XbU7b;", "nhkrxQ", "Lcom/paytm/android/chat/utils/XbU7b;", "v5dmPkk", "()Lcom/paytm/android/chat/utils/XbU7b;", "setMAudioHandler", "(Lcom/paytm/android/chat/utils/XbU7b;)V", "mAudioHandler", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "gzG2nSGx", "Ljava/util/ArrayList;", "chatMessageList", "Lcom/google/android/material/snackbar/Snackbar;", "aunfN", "Lcom/google/android/material/snackbar/Snackbar;", "snackbar", "lxTJQA", "I", "lastPosition", "", "c7YX1WU9", "Z", "fromForward", "unpHX", "isAudioServiceBinded", "jac3rpKK", "Ljava/lang/String;", "mUrl", "egwiL", "mUrlMessageId", "Lcom/paytm/android/chat/services/MediaPlayerService;", "hPPIn", "Lcom/paytm/android/chat/services/MediaPlayerService;", "qOG2riO", "()Lcom/paytm/android/chat/services/MediaPlayerService;", "sKXAQ1t", "(Lcom/paytm/android/chat/services/MediaPlayerService;)V", "mMediaPlayerSvc", "Landroid/content/ServiceConnection;", "tEbMphw", "Landroid/content/ServiceConnection;", "mediaPlayerServiceConnection", "vzUOf", "MY3jR", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class APCFullScreenSharedFilesActivity extends APCBaseActivity<M2.AAnYcst, VPCFullScreenVM, Y2.H8UuVVi> implements p156f2.H8UuVVi {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public Snackbar snackbar;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public boolean fromForward;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public ArrayList chatMessageList;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public MediaPlayerService mMediaPlayerSvc;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public com.paytm.android.chat.GU39Hcg genericChatInteractionHelper;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public com.paytm.android.chat.managers.syncing.MY3jR syncManager;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public boolean isAudioServiceBinded;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public com.paytm.android.chat.contact.GU39Hcg contactsManager;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int tsE7SX = 8;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final Lazy viewModel = new androidx.lifecycle.D4KLUvX(Reflection.getOrCreateKotlinClass(VPCFullScreenVM.class), new com.paytm.android.chat.base.RFQ3AA8(this), new com.paytm.android.chat.base.LNd998w(this), null, 8, null);

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final Lazy binding = p341l3.LNd998w.aXYSYCVY(this, AAnYcst.INSTANCE);

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public final Lazy messageId = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.activity.ECK8f
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return APCFullScreenSharedFilesActivity.kZTVc(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public final Lazy fullScreenAdapter = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.activity.ZTkvew3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return APCFullScreenSharedFilesActivity.fUgw8K(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public com.paytm.android.chat.utils.XbU7b mAudioHandler = new com.paytm.android.chat.utils.XbU7b(new WeakReference(this));

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public int lastPosition = -1;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public String mUrl = "";

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public String mUrlMessageId = "";

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public ServiceConnection mediaPlayerServiceConnection = new LNd998w();

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst extends FunctionReferenceImpl implements Function1 {
        public static final AAnYcst INSTANCE = new AAnYcst();

        public AAnYcst() {
            super(1, M2.AAnYcst.class, "inflate", "inflate(Landroid/view/LayoutInflater;)Lcom/paytm/android/chat/databinding/ChatActivityFullScreenSharedFilesBinding;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final M2.AAnYcst invoke(LayoutInflater p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            return M2.AAnYcst.eLbhX59K(p10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements ServiceConnection {
        public LNd998w() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Intrinsics.checkNotNullParameter(componentName, "componentName");
            Intrinsics.checkNotNullParameter(iBinder, "iBinder");
            if (iBinder instanceof MediaPlayerService.XbU7b) {
                APCFullScreenSharedFilesActivity.this.sKXAQ1t(((MediaPlayerService.XbU7b) iBinder).eszJ2B0a());
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            Intrinsics.checkNotNullParameter(componentName, "componentName");
            MediaPlayerService mMediaPlayerSvc = APCFullScreenSharedFilesActivity.this.getMMediaPlayerSvc();
            if (mMediaPlayerSvc != null) {
                mMediaPlayerSvc.zDWsfFRp();
            }
        }
    }

    /* JADX INFO: renamed from: com.paytm.android.chat.activity.APCFullScreenSharedFilesActivity$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a(Activity activity, String messageId, String channelUrl) {
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
            if (activity != null) {
                Intent intent = new Intent(activity, (Class<?>) APCFullScreenSharedFilesActivity.class);
                intent.putExtra("message_id", messageId);
                intent.putExtra("channelUrl", channelUrl);
                activity.startActivity(intent);
            }
        }

        public Companion() {
        }
    }

    private final void d2pAT() {
        xDFeab8G().xINpNt2d.setAdapter(wF4dOnYr());
        xDFeab8G().xINpNt2d.setClipToPadding(false);
        xDFeab8G().xINpNt2d.setClipChildren(false);
        xDFeab8G().xINpNt2d.setOffscreenPageLimit(2);
        xDFeab8G().xINpNt2d.zPJpxWz(new RFQ3AA8());
    }

    public static final p156f2.SFMiYa fUgw8K(APCFullScreenSharedFilesActivity aPCFullScreenSharedFilesActivity) {
        return new p156f2.SFMiYa(aPCFullScreenSharedFilesActivity);
    }

    public static final String kZTVc(APCFullScreenSharedFilesActivity aPCFullScreenSharedFilesActivity) {
        String stringExtra;
        Intent intent = aPCFullScreenSharedFilesActivity.getIntent();
        return (intent == null || (stringExtra = intent.getStringExtra("message_id")) == null) ? "-1" : stringExtra;
    }

    public static final void v8p4FNN(APCFullScreenSharedFilesActivity aPCFullScreenSharedFilesActivity, MediaPlayer mediaPlayer) {
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.reset();
            aPCFullScreenSharedFilesActivity.mUrl = "";
            aPCFullScreenSharedFilesActivity.mUrlMessageId = "";
        }
    }

    public static final void x1WJE9FH(APCFullScreenSharedFilesActivity aPCFullScreenSharedFilesActivity, View view) {
        aPCFullScreenSharedFilesActivity.finish();
    }

    public final String b1ifR025() {
        return (String) this.messageId.getValue();
    }

    @Override // com.paytm.android.chat.base.APCBaseActivity
    /* JADX INFO: renamed from: dJso1, reason: merged with bridge method [inline-methods] */
    public void utI2b6(Y2.H8UuVVi state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (state instanceof Y2.H8UuVVi.LNd998w) {
            Y2.H8UuVVi.LNd998w lNd998w = (Y2.H8UuVVi.LNd998w) state;
            wF4dOnYr().submitList(lNd998w.eszJ2B0a());
            Iterator it2 = lNd998w.eszJ2B0a().iterator();
            int i10 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i10 = -1;
                    break;
                } else if (Intrinsics.areEqual(((ChatMessageDataModel) it2.next()).messageId, b1ifR025())) {
                    break;
                } else {
                    i10++;
                }
            }
            this.chatMessageList = new ArrayList(lNd998w.eszJ2B0a());
            if (this.fromForward || this.lastPosition != -1) {
                xDFeab8G().xINpNt2d.setCurrentItem(this.lastPosition, false);
                return;
            } else {
                xDFeab8G().xINpNt2d.setCurrentItem(i10, false);
                return;
            }
        }
        if (Intrinsics.areEqual(state, Y2.H8UuVVi.RFQ3AA8.eszJ2B0a)) {
            finish();
            return;
        }
        if (!(state instanceof Y2.H8UuVVi.AAnYcst)) {
            if (state instanceof Y2.H8UuVVi.MY3jR) {
                Object systemService = getSystemService(Item.CTA_URL_TYPE_DOWNLOAD);
                DownloadManager downloadManager = systemService instanceof DownloadManager ? (DownloadManager) systemService : null;
                if (downloadManager != null) {
                    Y2.H8UuVVi.MY3jR mY3jR = (Y2.H8UuVVi.MY3jR) state;
                    xINpNt2d().kHUok5hr(downloadManager, mY3jR.aXYSYCVY(), mY3jR.eszJ2B0a());
                    return;
                }
                return;
            }
            return;
        }
        Y2.H8UuVVi.AAnYcst aAnYcst = (Y2.H8UuVVi.AAnYcst) state;
        if (aAnYcst.eszJ2B0a() instanceof z2.MY3jR.AAnYcst) {
            String string = getString(com.paytm.android.chat.LksRT6.chat_download_failed, ((z2.MY3jR.AAnYcst) aAnYcst.eszJ2B0a()).aXYSYCVY());
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            com.paytm.android.chat.Bv3FS.wtGiK9b(this, string);
        } else if (aAnYcst.eszJ2B0a() instanceof z2.MY3jR.W7Cnq5) {
            String string2 = getString(com.paytm.android.chat.LksRT6.chat_downloaded);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            com.paytm.android.chat.Bv3FS.wtGiK9b(this, string2);
        }
    }

    @Override // com.paytm.android.chat.base.APCBaseActivity
    public void dUMDR3() {
        xINpNt2d().zY0gbzI();
        d2pAT();
        xDFeab8G().gmzPK.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.chat.activity.ZQB7k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                APCFullScreenSharedFilesActivity.x1WJE9FH(this.njNibPNp, view);
            }
        });
        jac3rpKK(fc6oya3h.RFQ3AA8.eLbhX59K(this, com.paytm.android.chat.NUIvmoc.black), false);
    }

    public final void e6J7pX(ChatMessageDataModel chatMessageDataModel) {
        String string = getString(com.paytm.android.chat.LksRT6.chat_downloading_in_progress);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        com.paytm.android.chat.Bv3FS.wtGiK9b(this, string);
        Object systemService = getSystemService(Item.CTA_URL_TYPE_DOWNLOAD);
        DownloadManager downloadManager = systemService instanceof DownloadManager ? (DownloadManager) systemService : null;
        if (downloadManager != null) {
            xINpNt2d().kHUok5hr(downloadManager, CollectionsKt.listOf(chatMessageDataModel), true);
        }
    }

    public final void gYrer6() {
        MediaPlayerService mediaPlayerService;
        if (this.isAudioServiceBinded && (mediaPlayerService = this.mMediaPlayerSvc) != null) {
            mediaPlayerService.rjljd6i();
        }
        wF4dOnYr().rJCQt16(false);
        this.mAudioHandler.removeCallbacksAndMessages(null);
    }

    @Override // com.paytm.android.chat.base.ChatBaseActivity
    public com.paytm.android.chat.managers.syncing.MY3jR gmzPK() {
        com.paytm.android.chat.managers.syncing.MY3jR mY3jR = this.syncManager;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("syncManager");
        return null;
    }

    @Override // com.paytm.android.chat.base.ChatBaseActivity
    /* JADX INFO: renamed from: jLPNJQ, reason: merged with bridge method [inline-methods] */
    public VPCFullScreenVM xINpNt2d() {
        return (VPCFullScreenVM) this.viewModel.getValue();
    }

    public final void jMJwZ(String url) {
        Intent intent = new Intent(this, (Class<?>) MediaPlayerService.class);
        intent.putExtra("url", url);
        this.isAudioServiceBinded = bindService(intent, this.mediaPlayerServiceConnection, 1);
    }

    @Override // p156f2.H8UuVVi
    public void jQ1un5PA(ChatMessageDataModel chatMessageDataModel) {
        Intrinsics.checkNotNullParameter(chatMessageDataModel, "chatMessageDataModel");
        xcLzV(chatMessageDataModel);
    }

    @Override // p156f2.H8UuVVi
    public void m7KrVcu(int current) {
        MediaPlayerService mediaPlayerService;
        if (!this.isAudioServiceBinded || (mediaPlayerService = this.mMediaPlayerSvc) == null) {
            return;
        }
        mediaPlayerService.uTIfLNK0(current);
    }

    public final void nQhc4EwB(String message) {
        Snackbar snackbar = this.snackbar;
        if (snackbar != null) {
            snackbar.eImdmIyv();
        }
        ConstraintLayout constraintLayout = xDFeab8G().vo5p9AUA;
        Snackbar snackbarE13FQ6 = Snackbar.e13FQ6(xDFeab8G().vo5p9AUA, message, -1);
        this.snackbar = snackbarE13FQ6;
        if (snackbarE13FQ6 != null) {
            snackbarE13FQ6.kOOHmYh();
        }
    }

    @Override // com.paytm.android.chat.base.APCBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        if (this.isAudioServiceBinded) {
            unbindService(this.mediaPlayerServiceConnection);
        }
        this.mAudioHandler.removeCallbacksAndMessages(null);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        gYrer6();
        xINpNt2d().xaBTL6e();
    }

    @Override // com.paytm.android.chat.base.ChatBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        xINpNt2d().lAA5v0F();
    }

    @Override // p156f2.H8UuVVi
    public void owktvLvb() {
        gYrer6();
    }

    /* JADX INFO: renamed from: qOG2riO, reason: from getter */
    public final MediaPlayerService getMMediaPlayerSvc() {
        return this.mMediaPlayerSvc;
    }

    @Override // p156f2.H8UuVVi
    public void r5PETn(ChatMessageDataModel chatMessageDataModel) {
        Intrinsics.checkNotNullParameter(chatMessageDataModel, "chatMessageDataModel");
        e6J7pX(chatMessageDataModel);
    }

    public final void sKXAQ1t(MediaPlayerService mediaPlayerService) {
        this.mMediaPlayerSvc = mediaPlayerService;
    }

    @Override // com.paytm.android.chat.base.ChatBaseActivity
    public void sRtu3PUY() {
        String stringExtra;
        N2.MY3jR.eszJ2B0a().wtGiK9b(this);
        VPCFullScreenVM vPCFullScreenVMXINpNt2d = xINpNt2d();
        Intent intent = getIntent();
        vPCFullScreenVMXINpNt2d.lLajV96G((intent == null || (stringExtra = intent.getStringExtra("channelUrl")) == null) ? null : com.paytm.android.chat.Bv3FS.gA0EO(stringExtra));
    }

    public final void uvpAZ(String audioUrl, String messageId) {
        if (this.mMediaPlayerSvc == null || !this.isAudioServiceBinded) {
            jMJwZ(audioUrl);
            this.mUrl = audioUrl;
            this.mUrlMessageId = messageId;
        } else {
            if (Intrinsics.areEqual(this.mUrl, audioUrl) && Intrinsics.areEqual(this.mUrlMessageId, messageId)) {
                MediaPlayerService mediaPlayerService = this.mMediaPlayerSvc;
                if (mediaPlayerService != null) {
                    mediaPlayerService.zPJpxWz();
                }
            } else {
                MediaPlayerService mediaPlayerService2 = this.mMediaPlayerSvc;
                if (mediaPlayerService2 != null) {
                    mediaPlayerService2.dUI84(audioUrl);
                }
                this.mUrl = audioUrl;
                this.mUrlMessageId = messageId;
            }
            MediaPlayerService mediaPlayerService3 = this.mMediaPlayerSvc;
            if (mediaPlayerService3 != null) {
                mediaPlayerService3.uYRSwDm(new MediaPlayerService.N1vNRFSd() { // from class: com.paytm.android.chat.activity.AL02fFI
                    @Override // com.paytm.android.chat.services.MediaPlayerService.N1vNRFSd
                    public final void onCompletion(MediaPlayer mediaPlayer) {
                        APCFullScreenSharedFilesActivity.v8p4FNN(this.eszJ2B0a, mediaPlayer);
                    }
                });
            }
        }
        this.mAudioHandler.removeMessages(1);
        this.mAudioHandler.sendEmptyMessageDelayed(1, 500L);
    }

    /* JADX INFO: renamed from: v5dmPkk, reason: from getter */
    public final com.paytm.android.chat.utils.XbU7b getMAudioHandler() {
        return this.mAudioHandler;
    }

    @Override // com.paytm.android.chat.base.ChatBaseActivity
    public com.paytm.android.chat.contact.GU39Hcg vo5p9AUA() {
        com.paytm.android.chat.contact.GU39Hcg gU39Hcg = this.contactsManager;
        if (gU39Hcg != null) {
            return gU39Hcg;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contactsManager");
        return null;
    }

    @Override // com.paytm.android.chat.base.APCBaseActivity
    /* JADX INFO: renamed from: vuQglJb, reason: merged with bridge method [inline-methods] */
    public M2.AAnYcst xDFeab8G() {
        return (M2.AAnYcst) this.binding.getValue();
    }

    public final p156f2.SFMiYa wF4dOnYr() {
        return (p156f2.SFMiYa) this.fullScreenAdapter.getValue();
    }

    @Override // p156f2.H8UuVVi
    public void wzitIAJ8(String url, String messageId) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        if (gmzPK().rJCQt16()) {
            uvpAZ(url, messageId);
            return;
        }
        String string = getString(com.paytm.android.chat.LksRT6.chat_module_no_internet);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        nQhc4EwB(string);
    }

    public final void xcLzV(ChatMessageDataModel message) {
        try {
            Uri uri = Uri.parse(message.localFileUri);
            if (com.paytm.android.chat.Bv3FS.eszJ2B0a(this)) {
                Intent intent = new Intent();
                intent.setAction("android.intent.action.VIEW");
                intent.addFlags(1);
                intent.setDataAndType(uri, com.paytm.android.chat.utils.XR9Xco.aXYSYCVY(this, uri));
                startActivity(intent);
            }
        } catch (Exception unused) {
            String string = getString(com.paytm.android.chat.LksRT6.chat_module_open_file_error);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            com.paytm.android.chat.Bv3FS.jdF33N(this, string);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ViewPager2.HicDZW {
        public RFQ3AA8() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.HicDZW
        public void onPageSelected(int i10) {
            APCFullScreenSharedFilesActivity.this.lastPosition = i10;
            APCFullScreenSharedFilesActivity.this.gYrer6();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.HicDZW
        public void onPageScrollStateChanged(int i10) {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.HicDZW
        public void onPageScrolled(int i10, float f10, int i11) {
        }
    }
}
