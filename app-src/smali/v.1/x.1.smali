.class public final synthetic Lv/x;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr/g;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Lo/I;

.field public final synthetic l:Lo/I;


# direct methods
.method public synthetic constructor <init>(ILo/I;Lo/I;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lv/x;->j:I

    iput-object p2, p0, Lv/x;->k:Lo/I;

    iput-object p3, p0, Lv/x;->l:Lo/I;

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;)V
    .locals 3

    .line 1
    check-cast p1, Lo/H;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lv/x;->j:I

    .line 7
    .line 8
    iget-object v1, p0, Lv/x;->k:Lo/I;

    .line 9
    .line 10
    iget-object v2, p0, Lv/x;->l:Lo/I;

    .line 11
    .line 12
    invoke-interface {p1, v0, v1, v2}, Lo/H;->j(ILo/I;Lo/I;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
