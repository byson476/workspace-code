function hello(name, funcArg) {
  let msg = `${name} 님 안녕하세요`;
  funcArg(msg);
}
function forEach(array, userCallbackFunction) {
  for (let i = 0; i < array.length; i++) {
    userCallbackFunction(i, array[i]);
  }
}
