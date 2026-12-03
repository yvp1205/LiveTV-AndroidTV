.class public final synthetic LO/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LO/o;


# instance fields
.field public final synthetic j:LO/r;

.field public final synthetic k:LO/j;

.field public final synthetic l:Z

.field public final synthetic m:[I


# direct methods
.method public synthetic constructor <init>(LO/r;LO/j;Z[I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LO/d;->j:LO/r;

    iput-object p2, p0, LO/d;->k:LO/j;

    iput-boolean p3, p0, LO/d;->l:Z

    iput-object p4, p0, LO/d;->m:[I

    return-void
.end method


# virtual methods
.method public final e(ILo/P;[I)LS0/Z;
    .locals 10

    .line 1
    iget-object v0, p0, LO/d;->j:LO/r;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    new-instance v8, LO/e;

    .line 7
    .line 8
    invoke-direct {v8, v0}, LO/e;-><init>(LO/r;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LO/d;->m:[I

    .line 12
    .line 13
    aget v9, v0, p1

    .line 14
    .line 15
    invoke-static {}, LS0/I;->i()LS0/F;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const/4 v1, 0x0

    .line 20
    move v4, v1

    .line 21
    :goto_0
    iget v1, p2, Lo/P;->a:I

    .line 22
    .line 23
    if-ge v4, v1, :cond_0

    .line 24
    .line 25
    new-instance v1, LO/f;

    .line 26
    .line 27
    aget v6, p3, v4

    .line 28
    .line 29
    iget-object v5, p0, LO/d;->k:LO/j;

    .line 30
    .line 31
    iget-boolean v7, p0, LO/d;->l:Z

    .line 32
    .line 33
    move v2, p1

    .line 34
    move-object v3, p2

    .line 35
    invoke-direct/range {v1 .. v9}, LO/f;-><init>(ILo/P;ILO/j;IZLO/e;I)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, v1}, LS0/C;->a(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    add-int/lit8 v4, v4, 0x1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    invoke-virtual {v0}, LS0/F;->f()LS0/Z;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    return-object p1
.end method
