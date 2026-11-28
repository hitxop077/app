package androidx.mediarouter.app;

import android.R;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import androidx.appcompat.widget.BgOcqi;
import androidx.core.view.B7egvu;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.UvR31Td;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import o27dfwyf.Bv3FS;
import o27dfwyf.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class MediaRouteButton extends View {
    public static MY3jR sRtu3PUY;
    public int bBHqyf;
    public boolean cOkM2;
    public int ca3iT;
    public int dNE3s;
    public int fdmP9GD;
    public androidx.mediarouter.media.XbU7b gmzPK;
    public int i2VlO;
    public final androidx.mediarouter.media.W7Cnq5 njNibPNp;
    public Drawable pz7TsV;
    public final AAnYcst vo5p9AUA;
    public RFQ3AA8 vskcqLTQ;
    public boolean xINpNt2d;
    public boolean xnFvJEz;
    public N1vNRFSd zYD7SXW6;
    public ColorStateList zigsCJW;
    public static final SparseArray ytgMq = new SparseArray(2);
    public static final int[] lw3QOa = {R.attr.state_checked};
    public static final int[] qLTwSRg = {R.attr.state_checkable};

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends androidx.mediarouter.media.W7Cnq5.AAnYcst {
        public AAnYcst() {
        }

        @Override // androidx.mediarouter.media.W7Cnq5.AAnYcst
        public void aXYSYCVY(androidx.mediarouter.media.W7Cnq5 w7Cnq5, androidx.mediarouter.media.W7Cnq5.GU39Hcg gU39Hcg) {
            MediaRouteButton.this.aXYSYCVY();
        }

        @Override // androidx.mediarouter.media.W7Cnq5.AAnYcst
        public void dUI84(androidx.mediarouter.media.W7Cnq5 w7Cnq5, androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW) {
            MediaRouteButton.this.aXYSYCVY();
        }

        @Override // androidx.mediarouter.media.W7Cnq5.AAnYcst
        public void eLbhX59K(androidx.mediarouter.media.W7Cnq5 w7Cnq5, androidx.mediarouter.media.W7Cnq5.GU39Hcg gU39Hcg) {
            MediaRouteButton.this.aXYSYCVY();
        }

        @Override // androidx.mediarouter.media.W7Cnq5.AAnYcst
        public void eszJ2B0a(androidx.mediarouter.media.W7Cnq5 w7Cnq5, androidx.mediarouter.media.W7Cnq5.GU39Hcg gU39Hcg) {
            MediaRouteButton.this.aXYSYCVY();
        }

        @Override // androidx.mediarouter.media.W7Cnq5.AAnYcst
        public void ivfTYNl(androidx.mediarouter.media.W7Cnq5 w7Cnq5, androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW) {
            MediaRouteButton.this.aXYSYCVY();
        }

        @Override // androidx.mediarouter.media.W7Cnq5.AAnYcst
        public void oZ7qYn(androidx.mediarouter.media.W7Cnq5 w7Cnq5, androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW) {
            MediaRouteButton.this.aXYSYCVY();
        }

        @Override // androidx.mediarouter.media.W7Cnq5.AAnYcst
        public void qLLw0g(androidx.mediarouter.media.W7Cnq5 w7Cnq5, androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW) {
            MediaRouteButton.this.aXYSYCVY();
        }

        @Override // androidx.mediarouter.media.W7Cnq5.AAnYcst
        public void zDWsfFRp(androidx.mediarouter.media.W7Cnq5 w7Cnq5, androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW) {
            MediaRouteButton.this.aXYSYCVY();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends BroadcastReceiver {
        public boolean aXYSYCVY = true;
        public List eLbhX59K = new ArrayList();
        public final Context eszJ2B0a;

        public MY3jR(Context context) {
            this.eszJ2B0a = context;
        }

        public void aXYSYCVY(MediaRouteButton mediaRouteButton) {
            if (this.eLbhX59K.size() == 0) {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                this.eszJ2B0a.registerReceiver(this, intentFilter);
            }
            this.eLbhX59K.add(mediaRouteButton);
        }

        public void eLbhX59K(MediaRouteButton mediaRouteButton) {
            this.eLbhX59K.remove(mediaRouteButton);
            if (this.eLbhX59K.size() == 0) {
                this.eszJ2B0a.unregisterReceiver(this);
            }
        }

        public boolean eszJ2B0a() {
            return this.aXYSYCVY;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean z10;
            if (!"android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction()) || this.aXYSYCVY == (z10 = !intent.getBooleanExtra("noConnectivity", false))) {
                return;
            }
            this.aXYSYCVY = z10;
            Iterator it2 = this.eLbhX59K.iterator();
            while (it2.hasNext()) {
                ((MediaRouteButton) it2.next()).eLbhX59K();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class RFQ3AA8 extends AsyncTask {
        public final Context aXYSYCVY;
        public final int eszJ2B0a;

        public RFQ3AA8(int i10, Context context) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = context;
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public Drawable doInBackground(Void... voidArr) {
            if (((Drawable.ConstantState) MediaRouteButton.ytgMq.get(this.eszJ2B0a)) == null) {
                return this.aXYSYCVY.getResources().getDrawable(this.eszJ2B0a);
            }
            return null;
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public void onCancelled(Drawable drawable) {
            eszJ2B0a(drawable);
        }

        public final void eszJ2B0a(Drawable drawable) {
            if (drawable != null) {
                MediaRouteButton.ytgMq.put(this.eszJ2B0a, drawable.getConstantState());
            }
            MediaRouteButton.this.vskcqLTQ = null;
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Drawable drawable) {
            if (drawable != null) {
                eszJ2B0a(drawable);
            } else {
                Drawable.ConstantState constantState = (Drawable.ConstantState) MediaRouteButton.ytgMq.get(this.eszJ2B0a);
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                MediaRouteButton.this.vskcqLTQ = null;
            }
            MediaRouteButton.this.setRemoteIndicatorDrawableInternal(drawable);
        }
    }

    public MediaRouteButton(Context context) {
        this(context, null);
    }

    private Activity getActivity() {
        for (Context context = getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }

    private FragmentManager getFragmentManager() {
        Activity activity = getActivity();
        if (activity instanceof FragmentActivity) {
            return ((FragmentActivity) activity).getSupportFragmentManager();
        }
        return null;
    }

    public void aXYSYCVY() {
        boolean z10;
        androidx.mediarouter.media.W7Cnq5.HicDZW hicDZWQ1ORKN = this.njNibPNp.q1ORKN();
        int iELbhX59K = (hicDZWQ1ORKN.sMxPLer() || !hicDZWQ1ORKN.gA0EO(this.gmzPK)) ? 0 : hicDZWQ1ORKN.eLbhX59K();
        if (this.i2VlO != iELbhX59K) {
            this.i2VlO = iELbhX59K;
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            dUI84();
            refreshDrawableState();
        }
        if (iELbhX59K == 1) {
            eszJ2B0a();
        }
        if (this.xINpNt2d) {
            setEnabled(this.xnFvJEz || this.njNibPNp.uYRSwDm(this.gmzPK, 1));
        }
        Drawable drawable = this.pz7TsV;
        if (drawable == null || !(drawable.getCurrent() instanceof AnimationDrawable)) {
            return;
        }
        AnimationDrawable animationDrawable = (AnimationDrawable) this.pz7TsV.getCurrent();
        if (this.xINpNt2d) {
            if ((z10 || iELbhX59K == 1) && !animationDrawable.isRunning()) {
                animationDrawable.start();
                return;
            }
            return;
        }
        if (iELbhX59K == 2) {
            if (animationDrawable.isRunning()) {
                animationDrawable.stop();
            }
            animationDrawable.selectDrawable(animationDrawable.getNumberOfFrames() - 1);
        }
    }

    public final void dUI84() {
        int i10;
        int i11 = this.i2VlO;
        if (i11 != 1) {
            i10 = i11 != 2 ? JQAVH.mr_cast_button_disconnected : JQAVH.mr_cast_button_connected;
        } else {
            i10 = JQAVH.mr_cast_button_connecting;
        }
        String string = getContext().getString(i10);
        setContentDescription(string);
        if (!this.cOkM2 || TextUtils.isEmpty(string)) {
            string = null;
        }
        BgOcqi.eszJ2B0a(this, string);
    }

    @Override // android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        if (this.pz7TsV != null) {
            this.pz7TsV.setState(getDrawableState());
            invalidate();
        }
    }

    public void eLbhX59K() {
        super.setVisibility((this.fdmP9GD != 0 || this.xnFvJEz || sRtu3PUY.eszJ2B0a()) ? this.fdmP9GD : 4);
        Drawable drawable = this.pz7TsV;
        if (drawable != null) {
            drawable.setVisible(getVisibility() == 0, false);
        }
    }

    public final void eszJ2B0a() {
        if (this.dNE3s > 0) {
            RFQ3AA8 rfq3aa8 = this.vskcqLTQ;
            if (rfq3aa8 != null) {
                rfq3aa8.cancel(false);
            }
            RFQ3AA8 rfq3aa9 = new RFQ3AA8(this.dNE3s, getContext());
            this.vskcqLTQ = rfq3aa9;
            this.dNE3s = 0;
            rfq3aa9.executeOnExecutor(AsyncTask.SERIAL_EXECUTOR, new Void[0]);
        }
    }

    public N1vNRFSd getDialogFactory() {
        return this.zYD7SXW6;
    }

    public androidx.mediarouter.media.XbU7b getRouteSelector() {
        return this.gmzPK;
    }

    public final boolean ivfTYNl(int i10) {
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager == null) {
            throw new IllegalStateException("The activity must be a subclass of FragmentActivity");
        }
        androidx.mediarouter.media.W7Cnq5.HicDZW hicDZWQ1ORKN = this.njNibPNp.q1ORKN();
        if (hicDZWQ1ORKN.sMxPLer() || !hicDZWQ1ORKN.gA0EO(this.gmzPK)) {
            if (fragmentManager.iQPti("android.support.v7.mediarouter:MediaRouteChooserDialogFragment") != null) {
                return false;
            }
            androidx.mediarouter.app.AAnYcst aAnYcstAXYSYCVY = this.zYD7SXW6.aXYSYCVY();
            aAnYcstAXYSYCVY.wPmIc(this.gmzPK);
            if (i10 == 2) {
                aAnYcstAXYSYCVY.dxmdhl6(true);
            }
            UvR31Td uvR31TdRtsRj = fragmentManager.rtsRj();
            uvR31TdRtsRj.ivfTYNl(aAnYcstAXYSYCVY, "android.support.v7.mediarouter:MediaRouteChooserDialogFragment");
            uvR31TdRtsRj.qLLw0g();
        } else {
            if (fragmentManager.iQPti("android.support.v7.mediarouter:MediaRouteControllerDialogFragment") != null) {
                return false;
            }
            LNd998w lNd998wELbhX59K = this.zYD7SXW6.eLbhX59K();
            lNd998wELbhX59K.lF33E(this.gmzPK);
            if (i10 == 2) {
                lNd998wELbhX59K.wPmIc(true);
            }
            UvR31Td uvR31TdRtsRj2 = fragmentManager.rtsRj();
            uvR31TdRtsRj2.ivfTYNl(lNd998wELbhX59K, "android.support.v7.mediarouter:MediaRouteControllerDialogFragment");
            uvR31TdRtsRj2.qLLw0g();
        }
        return true;
    }

    @Override // android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.pz7TsV;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode()) {
            return;
        }
        this.xINpNt2d = true;
        if (!this.gmzPK.osx7Pl0E()) {
            this.njNibPNp.eszJ2B0a(this.gmzPK, this.vo5p9AUA);
        }
        aXYSYCVY();
        sRtu3PUY.aXYSYCVY(this);
    }

    @Override // android.view.View
    public int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 1);
        androidx.mediarouter.media.W7Cnq5 w7Cnq5 = this.njNibPNp;
        if (w7Cnq5 != null) {
            w7Cnq5.zPJpxWz();
            int i11 = this.i2VlO;
            if (i11 == 1) {
                View.mergeDrawableStates(iArrOnCreateDrawableState, qLTwSRg);
                return iArrOnCreateDrawableState;
            }
            if (i11 == 2) {
                View.mergeDrawableStates(iArrOnCreateDrawableState, lw3QOa);
                return iArrOnCreateDrawableState;
            }
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        if (!isInEditMode()) {
            this.xINpNt2d = false;
            if (!this.gmzPK.osx7Pl0E()) {
                this.njNibPNp.mTWLV(this.vo5p9AUA);
            }
            sRtu3PUY.eLbhX59K(this);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.pz7TsV != null) {
            int paddingLeft = getPaddingLeft();
            int width = getWidth() - getPaddingRight();
            int paddingTop = getPaddingTop();
            int height = getHeight() - getPaddingBottom();
            int intrinsicWidth = this.pz7TsV.getIntrinsicWidth();
            int intrinsicHeight = this.pz7TsV.getIntrinsicHeight();
            int i10 = paddingLeft + (((width - paddingLeft) - intrinsicWidth) / 2);
            int i11 = paddingTop + (((height - paddingTop) - intrinsicHeight) / 2);
            this.pz7TsV.setBounds(i10, i11, intrinsicWidth + i10, intrinsicHeight + i11);
            this.pz7TsV.draw(canvas);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int i12 = this.ca3iT;
        Drawable drawable = this.pz7TsV;
        int iMax = Math.max(i12, drawable != null ? drawable.getIntrinsicWidth() + getPaddingLeft() + getPaddingRight() : 0);
        int i13 = this.bBHqyf;
        Drawable drawable2 = this.pz7TsV;
        int iMax2 = Math.max(i13, drawable2 != null ? drawable2.getIntrinsicHeight() + getPaddingTop() + getPaddingBottom() : 0);
        if (mode == Integer.MIN_VALUE) {
            size = Math.min(size, iMax);
        } else if (mode != 1073741824) {
            size = iMax;
        }
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(size2, iMax2);
        } else if (mode2 != 1073741824) {
            size2 = iMax2;
        }
        setMeasuredDimension(size, size2);
    }

    public final boolean osx7Pl0E() {
        ApplicationInfo applicationInfo;
        Context context = getContext();
        Intent intentPutExtra = new Intent().setAction("com.android.settings.panel.action.MEDIA_OUTPUT").putExtra("com.android.settings.panel.extra.PACKAGE_NAME", context.getPackageName()).putExtra("key_media_session_token", this.njNibPNp.rjljd6i());
        Iterator<ResolveInfo> it2 = context.getPackageManager().queryIntentActivities(intentPutExtra, 0).iterator();
        while (it2.hasNext()) {
            ActivityInfo activityInfo = it2.next().activityInfo;
            if (activityInfo != null && (applicationInfo = activityInfo.applicationInfo) != null && (applicationInfo.flags & 129) != 0) {
                context.startActivity(intentPutExtra);
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public boolean performClick() {
        boolean zPerformClick = super.performClick();
        if (!zPerformClick) {
            playSoundEffect(0);
        }
        eszJ2B0a();
        return zDWsfFRp() || zPerformClick;
    }

    public void setAlwaysVisible(boolean z10) {
        if (z10 != this.xnFvJEz) {
            this.xnFvJEz = z10;
            eLbhX59K();
            aXYSYCVY();
        }
    }

    public void setCheatSheetEnabled(boolean z10) {
        if (z10 != this.cOkM2) {
            this.cOkM2 = z10;
            dUI84();
        }
    }

    public void setDialogFactory(N1vNRFSd n1vNRFSd) {
        if (n1vNRFSd == null) {
            throw new IllegalArgumentException("factory must not be null");
        }
        this.zYD7SXW6 = n1vNRFSd;
    }

    public void setRemoteIndicatorDrawable(Drawable drawable) {
        this.dNE3s = 0;
        setRemoteIndicatorDrawableInternal(drawable);
    }

    public void setRemoteIndicatorDrawableInternal(Drawable drawable) {
        Drawable drawable2;
        RFQ3AA8 rfq3aa8 = this.vskcqLTQ;
        if (rfq3aa8 != null) {
            rfq3aa8.cancel(false);
        }
        Drawable drawable3 = this.pz7TsV;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.pz7TsV);
        }
        if (drawable != null) {
            if (this.zigsCJW != null) {
                drawable = kvnq9ju.MY3jR.jAM6dcNA(drawable.mutate());
                kvnq9ju.MY3jR.yxejkub(drawable, this.zigsCJW);
            }
            drawable.setCallback(this);
            drawable.setState(getDrawableState());
            drawable.setVisible(getVisibility() == 0, false);
        }
        this.pz7TsV = drawable;
        refreshDrawableState();
        if (this.xINpNt2d && (drawable2 = this.pz7TsV) != null && (drawable2.getCurrent() instanceof AnimationDrawable)) {
            AnimationDrawable animationDrawable = (AnimationDrawable) this.pz7TsV.getCurrent();
            int i10 = this.i2VlO;
            if (i10 == 1) {
                if (animationDrawable.isRunning()) {
                    return;
                }
                animationDrawable.start();
            } else if (i10 == 2) {
                if (animationDrawable.isRunning()) {
                    animationDrawable.stop();
                }
                animationDrawable.selectDrawable(animationDrawable.getNumberOfFrames() - 1);
            }
        }
    }

    public void setRouteSelector(androidx.mediarouter.media.XbU7b xbU7b) {
        if (xbU7b == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        if (this.gmzPK.equals(xbU7b)) {
            return;
        }
        if (this.xINpNt2d) {
            if (!this.gmzPK.osx7Pl0E()) {
                this.njNibPNp.mTWLV(this.vo5p9AUA);
            }
            if (!xbU7b.osx7Pl0E()) {
                this.njNibPNp.eszJ2B0a(xbU7b, this.vo5p9AUA);
            }
        }
        this.gmzPK = xbU7b;
        aXYSYCVY();
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        this.fdmP9GD = i10;
        eLbhX59K();
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.pz7TsV;
    }

    public boolean zDWsfFRp() {
        if (!this.xINpNt2d) {
            return false;
        }
        this.njNibPNp.zPJpxWz();
        return ivfTYNl(1);
    }

    public MediaRouteButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, o27dfwyf.MY3jR.mediaRouteButtonStyle);
    }

    public MediaRouteButton(Context context, AttributeSet attributeSet, int i10) {
        Drawable.ConstantState constantState;
        super(HicDZW.eszJ2B0a(context), attributeSet, i10);
        this.gmzPK = androidx.mediarouter.media.XbU7b.eLbhX59K;
        this.zYD7SXW6 = N1vNRFSd.eszJ2B0a();
        this.fdmP9GD = 0;
        Context context2 = getContext();
        int[] iArr = Bv3FS.MediaRouteButton;
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i10, 0);
        B7egvu.ajI4U(this, context2, iArr, attributeSet, typedArrayObtainStyledAttributes, i10, 0);
        if (isInEditMode()) {
            this.njNibPNp = null;
            this.vo5p9AUA = null;
            this.pz7TsV = getResources().getDrawable(typedArrayObtainStyledAttributes.getResourceId(Bv3FS.MediaRouteButton_externalRouteEnabledDrawableStatic, 0));
            return;
        }
        this.njNibPNp = androidx.mediarouter.media.W7Cnq5.oZ7qYn(context2);
        this.vo5p9AUA = new AAnYcst();
        if (sRtu3PUY == null) {
            sRtu3PUY = new MY3jR(context2.getApplicationContext());
        }
        this.zigsCJW = typedArrayObtainStyledAttributes.getColorStateList(Bv3FS.MediaRouteButton_mediaRouteButtonTint);
        this.ca3iT = typedArrayObtainStyledAttributes.getDimensionPixelSize(Bv3FS.MediaRouteButton_android_minWidth, 0);
        this.bBHqyf = typedArrayObtainStyledAttributes.getDimensionPixelSize(Bv3FS.MediaRouteButton_android_minHeight, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(Bv3FS.MediaRouteButton_externalRouteEnabledDrawableStatic, 0);
        this.dNE3s = typedArrayObtainStyledAttributes.getResourceId(Bv3FS.MediaRouteButton_externalRouteEnabledDrawable, 0);
        typedArrayObtainStyledAttributes.recycle();
        int i11 = this.dNE3s;
        if (i11 != 0 && (constantState = (Drawable.ConstantState) ytgMq.get(i11)) != null) {
            setRemoteIndicatorDrawable(constantState.newDrawable());
        }
        if (this.pz7TsV == null) {
            if (resourceId != 0) {
                Drawable.ConstantState constantState2 = (Drawable.ConstantState) ytgMq.get(resourceId);
                if (constantState2 != null) {
                    setRemoteIndicatorDrawableInternal(constantState2.newDrawable());
                } else {
                    RFQ3AA8 rfq3aa8 = new RFQ3AA8(resourceId, getContext());
                    this.vskcqLTQ = rfq3aa8;
                    rfq3aa8.executeOnExecutor(AsyncTask.SERIAL_EXECUTOR, new Void[0]);
                }
            } else {
                eszJ2B0a();
            }
        }
        dUI84();
        setClickable(true);
    }
}
