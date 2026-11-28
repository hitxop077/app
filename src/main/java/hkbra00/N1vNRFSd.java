package hkbra00;

import java.text.BreakIterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class N1vNRFSd extends AAnYcst {
    public final BreakIterator aXYSYCVY;
    public final CharSequence eszJ2B0a;

    public N1vNRFSd(CharSequence charSequence) {
        this.eszJ2B0a = charSequence;
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(charSequence.toString());
        this.aXYSYCVY = characterInstance;
    }

    @Override // hkbra00.AAnYcst
    public int ivfTYNl(int i10) {
        return this.aXYSYCVY.following(i10);
    }

    @Override // hkbra00.AAnYcst
    public int osx7Pl0E(int i10) {
        return this.aXYSYCVY.preceding(i10);
    }
}
