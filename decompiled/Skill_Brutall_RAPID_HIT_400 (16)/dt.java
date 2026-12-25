/*
 * Decompiled with CFR 0.152.
 */
public final class dt {
    private int a = 0;
    private int b;
    private boolean c = false;

    public final void a(int n2) {
        this.a = n2;
        this.c = false;
        switch (this.a) {
            case 0: {
                this.b = 4;
                return;
            }
            case 1: {
                this.b = 6;
                return;
            }
            case 6: {
                this.b = 30;
                this.c = true;
                return;
            }
            case 2: {
                this.b = 12;
                return;
            }
            case 5: {
                this.b = 8;
                return;
            }
            case 10: {
                this.b = 22;
                this.c = true;
                return;
            }
            case 7: {
                this.b = 16;
                return;
            }
            case 8: {
                this.b = 10;
                return;
            }
            case 11: {
                this.b = 11;
                this.c = true;
                return;
            }
            case 16: {
                this.b = 6;
                this.c = true;
            }
        }
    }

    public final void a(fa fa2) {
        block50: {
            switch (this.a) {
                case 3: {
                    if (fa2.cP < 2) {
                        fa2.ce = 5;
                        fa2.dW = 4;
                    } else {
                        fa2.i(1);
                        fa2.dW = fa2.cP + 2;
                        if (fa2.cP < 6) {
                            fa2.ce = 4;
                        } else {
                            fa2.cF = 0;
                            fa2.ce = 0;
                            fa2.ba = 0;
                            fa2.dW = 0;
                        }
                    }
                    break block50;
                }
                case 13: {
                    if (fa2.cP < 12) {
                        fa2.ce = 5;
                        fa2.dW = 4;
                    } else if (fa2.cP < 30) {
                        if (fa2.cP < 14) {
                            fa2.dW = fa2.cP - 8;
                            fa2.ce = 4;
                        } else if (fa2.cP % 2 == 0) {
                            fa2.i(1);
                            fa2.dW = 4;
                            fa2.ce = 5;
                        } else {
                            fa2.dW = 7;
                            fa2.ce = 4;
                        }
                    } else {
                        fa2.cF = 0;
                        fa2.ce = 0;
                        fa2.ba = 0;
                        fa2.dW = 0;
                    }
                    break block50;
                }
                case 15: {
                    if (fa2.cP < 26) {
                        fa2.ce = 5;
                        fa2.dW = 4;
                        if (fa2.cP >= 12) {
                            fa2.i(1);
                        }
                    } else if (fa2.cP < 30) {
                        fa2.dW = fa2.cP - 22;
                        fa2.ce = 4;
                        if (fa2.dW > 7) {
                            fa2.dW = 7;
                        }
                    } else {
                        fa2.cF = 0;
                        fa2.ce = 0;
                        fa2.ba = 0;
                        fa2.dW = 0;
                    }
                    break block50;
                }
                case 4: {
                    if (fa2.cP < 4) {
                        fa2.ce = 4;
                        fa2.dW = 4;
                    } else {
                        fa2.i(1);
                        fa2.dW = fa2.cP;
                        if (fa2.cP < 10) {
                            fa2.ce = 5;
                        } else {
                            fa2.cF = 0;
                            fa2.ce = 0;
                            fa2.ba = 0;
                            fa2.dW = 0;
                        }
                    }
                    break block50;
                }
                case 12: {
                    if (fa2.cP >= 30) {
                        break;
                    }
                    break block50;
                }
                case 14: {
                    if (fa2.bx == 3) {
                        if (fa2.cP < 2) {
                            fa2.ce = 5;
                            fa2.dW = 4;
                        } else {
                            fa2.i(1);
                            fa2.dW = fa2.cP + 2;
                            if (fa2.cP < 6) {
                                fa2.ce = 4;
                            } else {
                                fa2.cF = 0;
                                fa2.ce = 0;
                                fa2.ba = 0;
                                fa2.dW = 0;
                            }
                        }
                    } else if (fa2.cP < 4) {
                        fa2.ce = 4;
                        fa2.dW = 4;
                    } else {
                        fa2.i(1);
                        fa2.dW = fa2.cP;
                        if (fa2.cP < 8) {
                            fa2.ce = 5;
                        } else {
                            fa2.cF = 0;
                            fa2.ce = 0;
                            fa2.ba = 0;
                            fa2.dW = 0;
                        }
                    }
                    break block50;
                }
                case 9: {
                    if (fa2.cP < 30) {
                        fa2.ce = 4;
                        if (fa2.bx == 3) {
                            fa2.ce = 5;
                        }
                        fa2.dW = 4;
                    } else {
                        fa2.cF = 0;
                        fa2.ce = 0;
                        fa2.ba = 0;
                        fa2.dW = 0;
                    }
                    break block50;
                }
                default: {
                    if (fa2.cP < this.b) {
                        fa2.ce = 4;
                        if (this.c) {
                            fa2.ce = 5;
                        }
                        fa2.dW = 4;
                        if (fa2.dW > 4) {
                            fa2.dW = 4;
                        }
                    } else {
                        fa2.i(1);
                        fa2.dW = fa2.cP - (this.b - 4);
                        if (fa2.cP >= this.b + 4) break;
                        fa2.ce = 5;
                        if (this.c) {
                            fa2.ce = 4;
                        }
                    }
                    break block50;
                }
            }
            fa2.cF = 0;
            fa2.ce = 0;
            fa2.ba = 0;
            fa2.dW = 0;
        }
        ++fa2.cP;
    }
}

