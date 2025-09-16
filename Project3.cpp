/**
 * NAME: Pranav Krishnm
 * EID: pk23377
 * Spring 2025
 * Speight
 */

#include "UTQueue.h"
#include <assert.h>
#include <stdbool.h>
#include <stdint.h>
#include <stdio.h> 
#include <stdlib.h>

/*
 * ALREADY DONE FOR YOU
 * Prints the passed in queue to make it easy to visualize.
 */
void utqueueprint(UTQueue *src) {
  printf("[");
  for (int i = 0; i < src->size - 1; i++)
    printf("%d, ", src->data[i]);
  printf("%d]\n", src->data[src->size - 1]);
}

/*
 * Allocate a UTQueue on the heap.
 * The size of the input array is n.
 * Initialize the queue correctly by copying src
 * Return a pointer to the newly created UTQueue.
 */
UTQueue *utqueuedup(const int *src, int n) {
  UTQueue* utqueueptr = (UTQueue*)malloc(sizeof(UTQueue));
  if utqueueptr == 0
  int* utqueueptr->data = (int*)malloc(sizeof(*src)*n);
  utqueueptr->size = n;
  for(int i=0; i<n; i++){
    utqueueptr[i] = src[i];
  }
  return utqueueptr;

  }

/*
 * Free all memory associated with the given UTQueue.
 */
void utqueuefree(UTQueue *self) {
  free(self->data);
  free(self);

  return NULL;
}
/*
 * Push (enqueue) an integer "value" into the queue.
 */
UTQueue *utqueuepush(UTQueue *src, int value) { 
src->size += 1
int src->data = (int *)realloc(src, sizeof(src*)(src->size));
for(i = src->size-1; i > 0; i--){
  src->data[i] = src->data[i-1];
  }
  src->data[0] = value;

  return NULL;
}
/*
 * Pop (dequeue) an element from the queue
 * should fail an assertion if the queue is empty
 */
int utqueuepop(UTQueue *src) {

  assert(src->size != 0); // change false to make this assertion fail only if src has 0
                 // elements.
                 
    int src->data = (int*)realloc(src, sizeof(src*)(src->size));

  return NULL;
}

/*
 * Reverses the queue in src.
 */
UTQueue *utqueuerev(UTQueue *src) { 
  int j = src->size - 1
  int temp = 0;
  for(int i = 0; i< (src->size)/2; i++){
    temp = src->data[i];
    src->data[i] = src->data[j];
    src->data[j] = temp;
    j--
  }
  return NULL; 
  }


/*
 * combines the elements of UTQueues dst and src INTO dst.
 * src should be deleted after the combination
 */
UTQueue *utqueuecombine(UTQueue *dst, UTQueue *src) { 
  int* newarr =(int*)malloc(sizeof(int)*(dst->size + src->size));
  for(int i= 0;i<(dst->size + src->size); i++){
    if(i<dst->size){
      newarr[i] = dst->size[i];
    }else{
      newarr[i] = src->size[i-dst->size];
    }
    
  }
  dst->data = newarr;

  dst->size = dst->size + src->size;
  
  utqueuefree(src);
  return NULL; 
  }

/*
 * Swap the two queues.
 * q1 should "have" the contents of q2 and vice verse.
 * There is more than one way to do this
 */
void utqueueswap(UTQueue *q1, UTQueue *q2) {
  int tempsize = q1->size;
  int temparr = q1->data;
  q1->size = q2->size;
  q1->data = q2->data;
  q2->size = tempsize;
  q2->data = temparr;

}

/*
 * Copy values from src array into dst.
 * Assume dst is a valid UTQueue.
 * src is an array of numbers.
 * Do not allocate any additional storage: only copy as many numbers
 * as will actually fit into the current UTQueue dst.
 * If all of src can fit into dst, leave the remaining ints in dst.
 * return the pointer to dst with the changes.
 */
UTQueue *utqueuecpy(UTQueue *dst, const int *src, int n) { 
  for(int i=0; i < dst->size; i++){
    if(i < n){
    dst->data[i] = src[i];
    }
  }
  return dst;
  }
