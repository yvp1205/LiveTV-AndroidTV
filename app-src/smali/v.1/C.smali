.class public final Lv/C;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lv/S;


# instance fields
.field public final a:Ljava/lang/Object;

.field public b:Lo/O;


# direct methods
.method public constructor <init>(Ljava/lang/Object;LL/y;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lv/C;->a:Ljava/lang/Object;

    .line 5
    .line 6
    iget-object p1, p2, LL/y;->x:LL/w;

    .line 7
    .line 8
    iput-object p1, p0, Lv/C;->b:Lo/O;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lv/C;->a:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()Lo/O;
    .locals 1

    .line 1
    iget-object v0, p0, Lv/C;->b:Lo/O;

    .line 2
    .line 3
    return-object v0
.end method
