.class public final synthetic LL/G;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr/c;


# instance fields
.field public final synthetic j:LA/f;

.field public final synthetic k:LL/u;

.field public final synthetic l:LI/g;

.field public final synthetic m:Ljava/io/IOException;

.field public final synthetic n:Z


# direct methods
.method public synthetic constructor <init>(LA/f;LL/u;LI/g;Ljava/io/IOException;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LL/G;->j:LA/f;

    iput-object p2, p0, LL/G;->k:LL/u;

    iput-object p3, p0, LL/G;->l:LI/g;

    iput-object p4, p0, LL/G;->m:Ljava/io/IOException;

    iput-boolean p5, p0, LL/G;->n:Z

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 7

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, LL/I;

    .line 3
    .line 4
    iget-object p1, p0, LL/G;->j:LA/f;

    .line 5
    .line 6
    iget v1, p1, LA/f;->a:I

    .line 7
    .line 8
    iget-object v2, p1, LA/f;->b:LL/C;

    .line 9
    .line 10
    iget-object v3, p0, LL/G;->k:LL/u;

    .line 11
    .line 12
    iget-object v4, p0, LL/G;->l:LI/g;

    .line 13
    .line 14
    iget-object v5, p0, LL/G;->m:Ljava/io/IOException;

    .line 15
    .line 16
    iget-boolean v6, p0, LL/G;->n:Z

    .line 17
    .line 18
    invoke-interface/range {v0 .. v6}, LL/I;->g(ILL/C;LL/u;LI/g;Ljava/io/IOException;Z)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
