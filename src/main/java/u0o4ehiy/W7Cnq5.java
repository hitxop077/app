package u0o4ehiy;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.SeekBar;
import com.google.android.gms.cast.framework.media.widget.CastSeekBar;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class W7Cnq5 extends View.AccessibilityDelegate {
    public final /* synthetic */ CastSeekBar eszJ2B0a;

    public /* synthetic */ W7Cnq5(CastSeekBar castSeekBar, XbU7b xbU7b) {
        this.eszJ2B0a = castSeekBar;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        accessibilityEvent.setClassName(SeekBar.class.getName());
        accessibilityEvent.setItemCount(this.eszJ2B0a.njNibPNp.aXYSYCVY);
        accessibilityEvent.setCurrentItemIndex(this.eszJ2B0a.getProgress());
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(SeekBar.class.getName());
        if (an89d.U080F.aXYSYCVY() && view.isEnabled()) {
            accessibilityNodeInfo.addAction(4096);
            accessibilityNodeInfo.addAction(8192);
        }
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i10, Bundle bundle) {
        if (!view.isEnabled()) {
            return false;
        }
        if (super.performAccessibilityAction(view, i10, bundle)) {
            return true;
        }
        if (an89d.U080F.aXYSYCVY() && (i10 == 4096 || i10 == 8192)) {
            this.eszJ2B0a.rjljd6i();
            CastSeekBar castSeekBar = this.eszJ2B0a;
            int i11 = castSeekBar.njNibPNp.aXYSYCVY / 20;
            if (i10 == 8192) {
                i11 = -i11;
            }
            castSeekBar.oZ7qYn(castSeekBar.getProgress() + i11);
            this.eszJ2B0a.zPJpxWz();
        }
        return false;
    }
}
