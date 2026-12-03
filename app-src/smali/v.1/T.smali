.class public final synthetic Lv/T;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LL/D;


# instance fields
.field public final synthetic a:Lv/a0;


# direct methods
.method public synthetic constructor <init>(Lv/a0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lv/T;->a:Lv/a0;

    return-void
.end method


# virtual methods
.method public final a(LL/a;Lo/O;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lv/T;->a:Lv/a0;

    .line 2
    .line 3
    iget-object p1, p1, Lv/a0;->e:Lv/J;

    .line 4
    .line 5
    iget-object p1, p1, Lv/J;->r:Lr/s;

    .line 6
    .line 7
    const/4 p2, 0x2

    .line 8
    invoke-virtual {p1, p2}, Lr/s;->d(I)V

    .line 9
    .line 10
    .line 11
    const/16 p2, 0x16

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Lr/s;->e(I)Z

    .line 14
    .line 15
    .line 16
    return-void
.end method
