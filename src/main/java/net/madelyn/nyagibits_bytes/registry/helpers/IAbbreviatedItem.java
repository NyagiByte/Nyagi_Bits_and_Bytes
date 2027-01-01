package net.madelyn.nyagibits_bytes.registry.helpers;

//This is used in GuiGraphicsMixin
public interface IAbbreviatedItem {
    boolean isAbbreviated();
    String getAbbreviation();
    float getAbbreviationScale();
    int getAbbreviationColorMain();
    int getAbbreviationColorShadow();
}
