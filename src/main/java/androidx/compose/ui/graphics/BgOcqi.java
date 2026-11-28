package androidx.compose.ui.graphics;

import android.graphics.Paint;
import android.graphics.Shader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class BgOcqi implements PEHS84h {
    public int aXYSYCVY;
    public Shader eLbhX59K;
    public Paint eszJ2B0a;
    public C0PPI ivfTYNl;
    public CpUzy zDWsfFRp;

    public BgOcqi(Paint paint) {
        this.eszJ2B0a = paint;
        this.aXYSYCVY = CuakH3s9.eszJ2B0a.nyeBEo();
    }

    @Override // androidx.compose.ui.graphics.PEHS84h
    public CpUzy aXYSYCVY() {
        return this.zDWsfFRp;
    }

    @Override // androidx.compose.ui.graphics.PEHS84h
    public Paint bsO5Vo() {
        return this.eszJ2B0a;
    }

    @Override // androidx.compose.ui.graphics.PEHS84h
    public void c1pvtY(float f10) {
        FsJiNjAN.oyaOvpOs(this.eszJ2B0a, f10);
    }

    @Override // androidx.compose.ui.graphics.PEHS84h
    public void eImdmIyv(int i10) {
        FsJiNjAN.bsO5Vo(this.eszJ2B0a, i10);
    }

    @Override // androidx.compose.ui.graphics.PEHS84h
    public void eLbhX59K(float f10) {
        FsJiNjAN.qLLw0g(this.eszJ2B0a, f10);
    }

    @Override // androidx.compose.ui.graphics.PEHS84h
    public float eTQUrp() {
        return FsJiNjAN.rjljd6i(this.eszJ2B0a);
    }

    @Override // androidx.compose.ui.graphics.PEHS84h
    public float eszJ2B0a() {
        return FsJiNjAN.eLbhX59K(this.eszJ2B0a);
    }

    @Override // androidx.compose.ui.graphics.PEHS84h
    public void fk0tr(CpUzy cpUzy) {
        this.zDWsfFRp = cpUzy;
        FsJiNjAN.uYRSwDm(this.eszJ2B0a, cpUzy);
    }

    @Override // androidx.compose.ui.graphics.PEHS84h
    public void gA0EO(Shader shader) {
        this.eLbhX59K = shader;
        FsJiNjAN.rJCQt16(this.eszJ2B0a, shader);
    }

    @Override // androidx.compose.ui.graphics.PEHS84h
    public void jAM6dcNA(int i10) {
        FsJiNjAN.rtsRj(this.eszJ2B0a, i10);
    }

    @Override // androidx.compose.ui.graphics.PEHS84h
    public C0PPI jdF33N() {
        return this.ivfTYNl;
    }

    @Override // androidx.compose.ui.graphics.PEHS84h
    public void mK94T(float f10) {
        FsJiNjAN.n84TFkA9(this.eszJ2B0a, f10);
    }

    @Override // androidx.compose.ui.graphics.PEHS84h
    public void mTWLV(int i10) {
        FsJiNjAN.yxejkub(this.eszJ2B0a, i10);
    }

    @Override // androidx.compose.ui.graphics.PEHS84h
    public float n84TFkA9() {
        return FsJiNjAN.oZ7qYn(this.eszJ2B0a);
    }

    @Override // androidx.compose.ui.graphics.PEHS84h
    public void nyeBEo(int i10) {
        if (CuakH3s9.gA0EO(this.aXYSYCVY, i10)) {
            return;
        }
        this.aXYSYCVY = i10;
        FsJiNjAN.q1ORKN(this.eszJ2B0a, i10);
    }

    @Override // androidx.compose.ui.graphics.PEHS84h
    public int oyaOvpOs() {
        return FsJiNjAN.dUI84(this.eszJ2B0a);
    }

    @Override // androidx.compose.ui.graphics.PEHS84h
    public int rJCQt16() {
        return FsJiNjAN.osx7Pl0E(this.eszJ2B0a);
    }

    @Override // androidx.compose.ui.graphics.PEHS84h
    public void rtsRj(long j10) {
        FsJiNjAN.uTIfLNK0(this.eszJ2B0a, j10);
    }

    @Override // androidx.compose.ui.graphics.PEHS84h
    public Shader sMxPLer() {
        return this.eLbhX59K;
    }

    @Override // androidx.compose.ui.graphics.PEHS84h
    public int uYRSwDm() {
        return this.aXYSYCVY;
    }

    @Override // androidx.compose.ui.graphics.PEHS84h
    public void wtGiK9b(C0PPI c0ppi) {
        FsJiNjAN.mTWLV(this.eszJ2B0a, c0ppi);
        this.ivfTYNl = c0ppi;
    }

    @Override // androidx.compose.ui.graphics.PEHS84h
    public void yxejkub(int i10) {
        FsJiNjAN.jAM6dcNA(this.eszJ2B0a, i10);
    }

    @Override // androidx.compose.ui.graphics.PEHS84h
    public int z3luKc() {
        return FsJiNjAN.ivfTYNl(this.eszJ2B0a);
    }

    @Override // androidx.compose.ui.graphics.PEHS84h
    public long zDWsfFRp() {
        return FsJiNjAN.zDWsfFRp(this.eszJ2B0a);
    }

    public BgOcqi() {
        this(FsJiNjAN.zPJpxWz());
    }
}
