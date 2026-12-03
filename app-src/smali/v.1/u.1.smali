.class public final synthetic Lv/u;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr/g;


# instance fields
.field public final synthetic j:Lv/D;


# direct methods
.method public synthetic constructor <init>(Lv/D;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv/u;->j:Lv/D;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public b(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Lo/H;

    .line 2
    .line 3
    iget-object v0, p0, Lv/u;->j:Lv/D;

    .line 4
    .line 5
    iget-object v0, v0, Lv/D;->J:Lo/G;

    .line 6
    .line 7
    invoke-interface {p1, v0}, Lo/H;->w(Lo/G;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
