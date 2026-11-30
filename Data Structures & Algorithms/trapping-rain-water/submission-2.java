class Solution {
    public int trap(int[] height) {

        int n=height.length;

        int rIndex=n-2;
        int lIndex=1;

        int rmax=height[n-1];
        int lmax=height[0];
        int water=0;

        while(rIndex>=lIndex){
            int waterAtI=0;
            if(lmax>=rmax){

                waterAtI=rmax-height[rIndex];
                if(waterAtI>0){
                    water+=waterAtI;
                }

                rmax=Math.max(rmax,height[rIndex]);

                rIndex--;

                

            }
            else{

                 waterAtI=lmax-height[lIndex];
                if(waterAtI>0){
                    water+=waterAtI;
                }

                lmax=Math.max(lmax,height[lIndex]);

                lIndex++;

            }
        }


        return water;
        


    }
}
