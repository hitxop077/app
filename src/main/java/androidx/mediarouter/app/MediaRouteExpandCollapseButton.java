package androidx.mediarouter.app;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.AnimationDrawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageButton;
import o27dfwyf.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
class MediaRouteExpandCollapseButton extends AppCompatImageButton {
    public View.OnClickListener dNE3s;
    public final String fdmP9GD;
    public boolean pz7TsV;
    public final String vskcqLTQ;
    public final AnimationDrawable xINpNt2d;
    public final AnimationDrawable zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MediaRouteExpandCollapseButton mediaRouteExpandCollapseButton = MediaRouteExpandCollapseButton.this;
            boolean z10 = mediaRouteExpandCollapseButton.pz7TsV;
            mediaRouteExpandCollapseButton.pz7TsV = !z10;
            if (z10) {
                mediaRouteExpandCollapseButton.setImageDrawable(mediaRouteExpandCollapseButton.xINpNt2d);
                MediaRouteExpandCollapseButton.this.xINpNt2d.start();
                MediaRouteExpandCollapseButton mediaRouteExpandCollapseButton2 = MediaRouteExpandCollapseButton.this;
                mediaRouteExpandCollapseButton2.setContentDescription(mediaRouteExpandCollapseButton2.fdmP9GD);
            } else {
                mediaRouteExpandCollapseButton.setImageDrawable(mediaRouteExpandCollapseButton.zYD7SXW6);
                MediaRouteExpandCollapseButton.this.zYD7SXW6.start();
                MediaRouteExpandCollapseButton mediaRouteExpandCollapseButton3 = MediaRouteExpandCollapseButton.this;
                mediaRouteExpandCollapseButton3.setContentDescription(mediaRouteExpandCollapseButton3.vskcqLTQ);
            }
            View.OnClickListener onClickListener = MediaRouteExpandCollapseButton.this.dNE3s;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    public MediaRouteExpandCollapseButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.dNE3s = onClickListener;
    }

    public MediaRouteExpandCollapseButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        AnimationDrawable animationDrawable = (AnimationDrawable) fc6oya3h.RFQ3AA8.osx7Pl0E(context, o27dfwyf.N1vNRFSd.mr_group_expand);
        this.zYD7SXW6 = animationDrawable;
        AnimationDrawable animationDrawable2 = (AnimationDrawable) fc6oya3h.RFQ3AA8.osx7Pl0E(context, o27dfwyf.N1vNRFSd.mr_group_collapse);
        this.xINpNt2d = animationDrawable2;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(HicDZW.osx7Pl0E(context, i10), PorterDuff.Mode.SRC_IN);
        animationDrawable.setColorFilter(porterDuffColorFilter);
        animationDrawable2.setColorFilter(porterDuffColorFilter);
        String string = context.getString(JQAVH.mr_controller_expand_group);
        this.fdmP9GD = string;
        this.vskcqLTQ = context.getString(JQAVH.mr_controller_collapse_group);
        setImageDrawable(animationDrawable.getFrame(0));
        setContentDescription(string);
        super.setOnClickListener(new MY3jR());
    }
}
