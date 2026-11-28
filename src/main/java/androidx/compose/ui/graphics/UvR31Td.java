package androidx.compose.ui.graphics;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class UvR31Td implements ZwLPSrZ {
    public final Bitmap aXYSYCVY;

    public UvR31Td(Bitmap bitmap) {
        this.aXYSYCVY = bitmap;
    }

    @Override // androidx.compose.ui.graphics.ZwLPSrZ
    public int aXYSYCVY() {
        return YcaGN.ivfTYNl(this.aXYSYCVY.getConfig());
    }

    public final Bitmap eLbhX59K() {
        return this.aXYSYCVY;
    }

    @Override // androidx.compose.ui.graphics.ZwLPSrZ
    public void eszJ2B0a() {
        this.aXYSYCVY.prepareToDraw();
    }

    @Override // androidx.compose.ui.graphics.ZwLPSrZ
    public int getHeight() {
        return this.aXYSYCVY.getHeight();
    }

    @Override // androidx.compose.ui.graphics.ZwLPSrZ
    public int getWidth() {
        return this.aXYSYCVY.getWidth();
    }
}
