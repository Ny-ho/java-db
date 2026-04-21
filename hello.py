MAX=5
stack=[]
top=-1
def  push(value):
    global top
    if top==MAX-1:
        print("stack overflow! cannot connect push element")
    else:  
        top+=1
        stack.append(value)
        print(f"{value} pushed into stack")
def pop():
    global top
    if top==-1:
        print("stack underflow,stack is empty")
    else:
        popped=stack.pop()
        print(f"{popped} popped from stack")
        top-=1
push(10)
push(20)
push(30)
push(40)
push(50)
push(70)
push(90)
pop()
pop()
pop()
pop()
pop()
