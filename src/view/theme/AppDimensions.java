package view.theme;

public class AppDimensions {

    private int buttonWidth;
    private int buttonHeight;
    private int inputWidth;
    private int inputHeight;
    private int borderRadius;
    private int padding;
    private int tableRowHeight;

    public AppDimensions() {
        buttonWidth   = 140;
        buttonHeight  = 35;
        inputWidth    = 250;
        inputHeight   = 30;
        borderRadius  = 8;
        padding       = 15;
        tableRowHeight = 24;
    }

    public int getButtonWidth() { return buttonWidth; }
    public void setButtonWidth(int buttonWidth) { this.buttonWidth = buttonWidth; }

    public int getButtonHeight() { return buttonHeight; }
    public void setButtonHeight(int buttonHeight) { this.buttonHeight = buttonHeight; }

    public int getInputWidth() { return inputWidth; }
    public void setInputWidth(int inputWidth) { this.inputWidth = inputWidth; }

    public int getInputHeight() { return inputHeight; }
    public void setInputHeight(int inputHeight) { this.inputHeight = inputHeight; }

    public int getBorderRadius() { return borderRadius; }
    public void setBorderRadius(int borderRadius) { this.borderRadius = borderRadius; }

    public int getPadding() { return padding; }
    public void setPadding(int padding) { this.padding = padding; }

    public int getTableRowHeight() { return tableRowHeight; }
    public void setTableRowHeight(int tableRowHeight) { this.tableRowHeight = tableRowHeight; }
}
