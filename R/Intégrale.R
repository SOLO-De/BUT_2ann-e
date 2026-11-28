
fun=function(x){
  return(x*x)
}
gauche=function(a,b,n,f){
  h=(b-a)/n
  s=seq(a,b-h,h)
  return(sum(f(s))*h)
}
droit=function(a,b,n,f){
  h=(b-a)/n
  s=seq(a+h,b,h)
  return(sum(f(s))*h)
}
mediane=function(a,b,n,f){
  h=(b-a)/n
  s=seq(a+(h/2),b-(h/2),h)
  return(sum(f(s))*h)
}

trapeze=function(a,b,n,f){
h=(b-a)/n
s1=seq(a+h,b,h)
s2=seq(a,b-h,h)
return(sum((f(s1)+f(s2))/2)*h)
}
simpsom=function(a,b,n,f){
  h=(b-a)/n
  h6=h/6
  s1=seq(1,n-1,1)
  s2=seq(0,n-1,,1)
  return (h6*f(a)+f(b)+2*sum(f(a+s1*k) +4*f(s2)))
}